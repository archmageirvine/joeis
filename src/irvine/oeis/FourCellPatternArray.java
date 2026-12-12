package irvine.oeis;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts rectangles avoiding specified words of length four on their axes.
 * @author Gregory Morse
 */
public class FourCellPatternArray extends UpperLeftTriangle {

  private static final int TRAIL = 3;
  private final int mAlphabet;
  private final int mBits;
  private final int mDigitMask;
  private final int mAlphabetMask;
  private final int[][] mAxes;
  private final int[][] mTransposed;
  private final Strip mRows;
  private final Strip mColumns;
  private final Map<Integer, Strip> mForward = new HashMap<>();
  private final Map<Integer, Strip> mReverse = new HashMap<>();

  /**
   * Construct the array.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of consecutive digits starting at zero
   * @param horizontal space-separated forbidden words read eastwards
   * @param vertical space-separated forbidden words read southwards
   * @param diagonal space-separated forbidden words read southeastwards
   * @param antidiagonal space-separated forbidden words read southwestwards
   */
  public FourCellPatternArray(final int offset, final int row, final int col, final int alphabet,
                              final String horizontal, final String vertical, final String diagonal, final String antidiagonal) {
    super(offset, row, col, -1);
    if (alphabet < 2 || alphabet > 4) {
      throw new IllegalArgumentException();
    }
    mAlphabet = alphabet;
    mBits = alphabet == 2 ? 1 : 2;
    mDigitMask = (1 << mBits) - 1;
    mAlphabetMask = (1 << mAlphabet) - 1;
    mAxes = new int[][] {parse(horizontal, false), parse(vertical, false), parse(diagonal, false), parse(antidiagonal, false)};
    mTransposed = new int[][] {mAxes[1], mAxes[0], mAxes[2], parse(antidiagonal, true)};
    mRows = new Strip(1, new int[][] {null, mAxes[0], null, null});
    mColumns = new Strip(1, new int[][] {null, mAxes[1], null, null});
    hasRAM(true);
  }

  private int[] parse(final String words, final boolean reverse) {
    if (words.isEmpty()) {
      return null;
    }
    final int[] mask = new int[1 << (TRAIL * mBits)];
    for (final String word : words.split(" ")) {
      if (word.length() != TRAIL + 1) {
        throw new IllegalArgumentException("Expected words of length four");
      }
      int key = 0;
      for (int k = 0; k <= TRAIL; ++k) {
        final int digit = word.charAt(reverse ? TRAIL - k : k) - '0';
        if (digit < 0 || digit >= mAlphabet) {
          throw new IllegalArgumentException("Digit outside alphabet");
        }
        key = key << mBits | digit;
      }
      mask[key >>> mBits] |= 1 << (key & mDigitMask);
    }
    return mask;
  }

  @FunctionalInterface
  private interface Digits {
    int at(int distance);
  }

  private final class Strip {
    private final int mWidth;
    private final int[] mStrides;
    private final int[][] mMasks;
    private final long mPackedMask;
    private final BigInteger mWideMask;
    private final List<Z> mCounts = new ArrayList<>();
    private PackedProfileCounts mPacked;
    private Map<BigInteger, Z> mWide;

    private Strip(final int width, final int[][] masks) {
      mWidth = width;
      mStrides = new int[] {1, width, width + 1, width - 1};
      mMasks = masks.clone();
      int needed = 0;
      for (int k = 0; k < mMasks.length; ++k) {
        if (width <= TRAIL && k != 1) {
          mMasks[k] = null;
        }
        if (mMasks[k] != null) {
          needed = Math.max(needed, mStrides[k]);
        }
      }
      final int profileBits = Math.multiplyExact(TRAIL * mBits, needed);
      if (profileBits < Long.SIZE) {
        mPackedMask = (1L << profileBits) - 1;
        mWideMask = null;
        mPacked = new PackedProfileCounts();
        mPacked.add(0, 1, null);
      } else {
        mPackedMask = 0;
        mWideMask = BigInteger.ONE.shiftLeft(profileBits).subtract(BigInteger.ONE);
        mWide = new HashMap<>();
        mWide.put(BigInteger.ZERO, Z.ONE);
      }
    }

    private int allowed(final Digits past, final int row, final int col) {
      int hits = 0;
      for (int k = 0; k < mMasks.length; ++k) {
        if (mMasks[k] != null
          && (k == 0 ? col >= TRAIL : row >= TRAIL)
          && (k != 2 || col >= TRAIL) && (k != 3 || col + TRAIL < mWidth)) {
          final int s = mStrides[k];
          final int prefix = (past.at(3 * s) << (2 * mBits)) | (past.at(2 * s) << mBits) | past.at(s);
          hits |= mMasks[k][prefix];
        }
      }
      return mAlphabetMask & ~hits;
    }

    private Z packedStep(final int row, final int col) {
      final PackedProfileCounts next = new PackedProfileCounts();
      Z total = Z.ZERO;
      for (int k = 0; k < mPacked.capacity(); ++k) {
        final long count = mPacked.count(k);
        if (count != 0) {
          final long key = mPacked.key(k);
          final Z large = count < 0 ? mPacked.large(key) : null;
          int permitted = allowed(d -> (int) (key >>> ((d - 1) * mBits)) & mDigitMask, row, col);
          if (col + 1 == mWidth && permitted != 0) {
            total = total.add((large == null ? Z.valueOf(count) : large).multiply(Integer.bitCount(permitted)));
          }
          while (permitted != 0) {
            final int digit = Integer.numberOfTrailingZeros(permitted);
            next.add((key << mBits | digit) & mPackedMask, count, large);
            permitted &= permitted - 1;
          }
        }
      }
      mPacked = next;
      return total;
    }

    private Z wideStep(final int row, final int col) {
      final Map<BigInteger, Z> next = new HashMap<>();
      Z total = Z.ZERO;
      for (final Map.Entry<BigInteger, Z> e : mWide.entrySet()) {
        final BigInteger key = e.getKey();
        int permitted = allowed(d -> key.shiftRight((d - 1) * mBits).intValue() & mDigitMask, row, col);
        if (col + 1 == mWidth && permitted != 0) {
          total = total.add(e.getValue().multiply(Integer.bitCount(permitted)));
        }
        while (permitted != 0) {
          final int digit = Integer.numberOfTrailingZeros(permitted);
          final BigInteger child = key.shiftLeft(mBits).or(BigInteger.valueOf(digit)).and(mWideMask);
          next.merge(child, e.getValue(), Z::add);
          permitted &= permitted - 1;
        }
      }
      mWide = next;
      return total;
    }

    private Z count(final int height) {
      while (mCounts.size() < height) {
        final int row = mCounts.size();
        Z total = Z.ZERO;
        for (int c = 0; c < mWidth; ++c) {
          total = mPacked != null ? packedStep(row, c) : wideStep(row, c);
        }
        mCounts.add(total);
      }
      return mCounts.get(height - 1);
    }
  }

  @Override
  public Z matrixElement(final int h, final int w) {
    final boolean across = w > TRAIL && mAxes[0] != null;
    final boolean down = h > TRAIL && mAxes[1] != null;
    final boolean diagonal = h > TRAIL && w > TRAIL && (mAxes[2] != null || mAxes[3] != null);
    if (!diagonal && !(across && down)) {
      if (across) {
        return mRows.count(w).pow(h);
      }
      if (down) {
        return mColumns.count(h).pow(w);
      }
      return Z.valueOf(mAlphabet).pow((long) h * w);
    }
    // Transposition exchanges the two cardinal axes and reverses the
    // southwest scan; southeast retains its orientation.
    return h >= w ? mForward.computeIfAbsent(w, k -> new Strip(k, mAxes)).count(h)
      : mReverse.computeIfAbsent(h, k -> new Strip(k, mTransposed)).count(w);
  }
}
