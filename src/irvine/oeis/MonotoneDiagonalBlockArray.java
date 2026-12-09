package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts binary rectangles whose 3 by 3 blocks have nondecreasing diagonal scores.
 * @author Gregory Morse
 */
public class MonotoneDiagonalBlockArray extends UpperLeftTriangle {

  /** Statistics of a binary triple. */
  public enum Statistic {
    /** Minimum. */
    MINIMUM(0, 0, 0, 1),
    /** Median. */
    MEDIAN(0, 0, 1, 1),
    /** Maximum. */
    MAXIMUM(0, 1, 1, 1),
    /** Sum. */
    SUM(0, 1, 2, 3);

    private final int[] mByOnes;

    Statistic(final int... byOnes) {
      mByOnes = byOnes;
    }
  }

  private final int[] mScores = new int[32];
  private final int mAntidiagonalOrder;
  private Strip mStrip;

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param diagonal statistic of a block's main diagonal
   * @param antidiagonal statistic of a block's antidiagonal
   * @param subtract subtract the antidiagonal statistic instead of adding it
   * @param orderedAntidiagonals also require scores nondecreasing from northeast to southwest
   */
  public MonotoneDiagonalBlockArray(final Statistic diagonal, final Statistic antidiagonal,
                                   final boolean subtract, final boolean orderedAntidiagonals) {
    super(1, 3, 3, -1);
    mAntidiagonalOrder = orderedAntidiagonals ? 1 : 0;
    for (int k = 0; k < mScores.length; ++k) {
      final int d = diagonal.mByOnes[Integer.bitCount(k & 0b10101)];
      final int a = antidiagonal.mByOnes[Integer.bitCount(k & 0b01110)];
      // Either sign gives scores in 0..6 after a constant translation.
      mScores[k] = subtract ? 3 + d - a : d + a;
    }
    hasRAM(true);
  }

  private abstract static class Strip {
    protected final int mWidth;
    protected final int mOrder;
    private final ArrayList<Z> mTotals = new ArrayList<>();

    private Strip(final int width, final int order) {
      mWidth = width;
      mOrder = order;
      mTotals.add(Z.ONE);
    }

    protected abstract void advance(final int row, final int col);

    protected abstract Iterable<Z> counts();

    private Z count(final int height) {
      while (mTotals.size() <= height) {
        final int row = mTotals.size() - 1;
        for (int col = 0; col < mWidth; ++col) {
          advance(row, col);
        }
        Z sum = Z.ZERO;
        for (final Z value : counts()) {
          sum = sum.add(value);
        }
        mTotals.add(sum);
      }
      return mTotals.get(height);
    }
  }

  private static int bit(final long word, final int index) {
    return (int) (word >>> index & 1);
  }

  private final class ProfileStrip extends Strip {
    private final int mBits;
    private final long mRawMask;
    private Map<Long, Z> mCounts = new HashMap<>();

    private ProfileStrip(final int width, final int order) {
      super(width, order);
      mBits = 2 * width + 2;
      mRawMask = (1L << mBits) - 1;
      mCounts.put(0L, Z.ONE);
    }

    private int score(final long word) {
      return mScores[bit(word, mBits)
                    | bit(word, mBits - 2) << 1
                    | bit(word, mWidth + 1) << 2
                    | bit(word, 2) << 3
                    | bit(word, 0) << 4];
    }

    private void extend(final long state, final long word, final Z count, final Map<Long, Z> next,
                        final int row, final int col) {
      long profile = state & ~mRawMask;
      if (row >= 2 && col >= 2) {
        final int shift = mBits + 3 * (col - 2);
        final int s = score(word);
        // The slots to the left belong to the current row, while this slot
        // and those to the right still belong to the preceding row.
        if (col > 2 && s < (profile >>> (shift - 3) & 7)) {
          return;
        }
        if (row > 2 && (s < (profile >>> shift & 7)
          || (mOrder != 0 && col + 1 < mWidth && (s - (profile >>> (shift + 3) & 7)) * mOrder < 0))) {
          return;
        }
        profile = (profile & ~(7L << shift)) | ((long) s << shift);
      }
      next.merge(profile | (word & mRawMask), count, Z::add);
    }

    @Override
    protected void advance(final int row, final int col) {
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        final long state = e.getKey();
        final long word = (state & mRawMask) << 1;
        extend(state, word, e.getValue(), next, row, col);
        extend(state, word | 1, e.getValue(), next, row, col);
      }
      mCounts = next;
    }

    @Override
    protected Iterable<Z> counts() {
      return mCounts.values();
    }
  }

  private final class RawStrip extends Strip {
    private final Z mMask;
    private Map<Z, Z> mCounts = new HashMap<>();

    private RawStrip(final int width, final int order) {
      super(width, order);
      mMask = Z.ONE.shiftLeft(3L * width + 2).subtract(1);
      mCounts.put(Z.ZERO, Z.ONE);
    }

    private int score(final Z word, final int offset) {
      return mScores[(word.testBit(offset + 2 * mWidth + 2) ? 1 : 0)
                    | (word.testBit(offset + 2 * mWidth) ? 2 : 0)
                    | (word.testBit(offset + mWidth + 1) ? 4 : 0)
                    | (word.testBit(offset + 2) ? 8 : 0)
                    | (word.testBit(offset) ? 16 : 0)];
    }

    private boolean valid(final Z word, final int row, final int col) {
      if (row < 2 || col < 2) {
        return true;
      }
      final int s = score(word, 0);
      return (col == 2 || s >= score(word, 1))
        && (row == 2 || (s >= score(word, mWidth)
          && (mOrder == 0 || col == mWidth - 1 || mOrder * (s - score(word, mWidth - 1)) >= 0)));
    }

    private void extend(final Z word, final Z count, final Map<Z, Z> next, final int row, final int col) {
      if (valid(word, row, col)) {
        next.merge(word.and(mMask), count, Z::add);
      }
    }

    @Override
    protected void advance(final int row, final int col) {
      final Map<Z, Z> next = new HashMap<>();
      for (final Map.Entry<Z, Z> e : mCounts.entrySet()) {
        final Z word = e.getKey().shiftLeft(1);
        // The latest required comparison reaches back 3 * width + 2
        // positions, so no earlier bits distinguish continuations.
        extend(word, e.getValue(), next, row, col);
        extend(word.setBit(0), e.getValue(), next, row, col);
      }
      mCounts = next;
    }

    @Override
    protected Iterable<Z> counts() {
      return mCounts.values();
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    if (width < 3) {
      return Z.ONE.shiftLeft((long) n * k);
    }
    // Transposition preserves the block score and swaps the horizontal
    // and vertical comparisons, but reverses the antidiagonal order.
    final int order = n < k ? -mAntidiagonalOrder : mAntidiagonalOrder;
    if (mStrip == null || mStrip.mWidth != width || mStrip.mOrder != order) {
      // The profile needs 2 * width + 2 raw bits and width - 2 scores
      // of three bits each. Use the arbitrary-size state beyond that.
      mStrip = 5L * width - 4 < Long.SIZE ? new ProfileStrip(width, order) : new RawStrip(width, order);
    }
    return mStrip.count(Math.max(n, k));
  }
}
