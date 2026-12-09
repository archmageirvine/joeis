package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * Counts line-sum arrays by retaining only reachable pairs of rows.
 * @author Gregory Morse
 */
public class SparseLocalLineSumArray extends LocalLineSumArray {

  private final int mAlphabet;
  private final int mBits;
  private final int mHorizontal;
  private final int mVertical;
  private final int mDiagonal;
  private final int mAntidiagonal;
  private Strip mStrip;

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero
   * @param horizontal bit mask of allowed row sums
   * @param vertical bit mask of allowed column sums
   * @param diagonal bit mask of allowed diagonal sums
   * @param antidiagonal bit mask of allowed antidiagonal sums
   */
  public SparseLocalLineSumArray(final int offset, final int row, final int col, final int alphabet,
                                 final int horizontal, final int vertical, final int diagonal, final int antidiagonal) {
    super(offset, row, col, alphabet, horizontal, vertical, diagonal, antidiagonal);
    mAlphabet = alphabet;
    mBits = 32 - Integer.numberOfLeadingZeros(alphabet - 1);
    mHorizontal = horizontal;
    mVertical = vertical;
    mDiagonal = diagonal;
    mAntidiagonal = antidiagonal;
  }

  private final class Strip extends MemorySequence {
    private final int mWidth;
    private final boolean mTranspose;
    private final int mRowBits;
    private final int mDigitMask;
    private final long mRowMask;
    private final long mTailMask;
    private final int[][] mChoices = new int[4][2 * mAlphabet - 1];
    private final ArrayList<int[]> mColumns = new ArrayList<>();
    private Map<Long, Z> mPairs;
    private int mHeight;

    private Strip(final int width, final boolean transpose) {
      super(1);
      mWidth = width;
      mTranspose = transpose;
      mRowBits = mBits * width;
      mDigitMask = (1 << mBits) - 1;
      mRowMask = (1L << mRowBits) - 1;
      mTailMask = (1L << (2 * mBits)) - 1;
      final int[] masks = {transpose ? mVertical : mHorizontal, transpose ? mHorizontal : mVertical,
                           mDiagonal, mAntidiagonal};
      for (int line = 0; line < masks.length; ++line) {
        for (int s = 0; s < mChoices[line].length; ++s) {
          mChoices[line][s] = masks[line] >>> s & ((1 << mAlphabet) - 1);
        }
      }
      for (int a = 0; a < mAlphabet; ++a) {
        for (int b = 0; b < mAlphabet; ++b) {
          for (int c = 0; c < mAlphabet; ++c) {
            if ((mChoices[1][a + b] & (1 << c)) != 0) {
              mColumns.add(new int[] {a, b, c});
            }
          }
        }
      }
    }

    private int digit(final long row, final int col) {
      return (int) (row >>> (mBits * (mWidth - 1 - col)) & mDigitMask);
    }

    private int sumTail(final long row) {
      return ((int) row & mDigitMask) + ((int) (row >>> mBits) & mDigitMask);
    }

    private Map<Long, Z> start() {
      // The first three rows are generated one column at a time. This
      // enforces vertical constraints immediately, without enumerating
      // or allocating all possible pairs of the first two rows.
      Map<Long, Z> counts = new HashMap<>();
      counts.put(0L, Z.ONE);
      for (int c = 0; c < mWidth; ++c) {
        final Map<Long, Z> next = new HashMap<>();
        for (final Map.Entry<Long, Z> e : counts.entrySet()) {
          final long state = e.getKey();
          final long topTail = state >>> (2 * mRowBits);
          final long middleRow = state >>> mRowBits & mRowMask;
          final long bottomRow = state & mRowMask;
          final int topHorizontal = mChoices[0][sumTail(topTail)];
          final int middleHorizontal = mChoices[0][sumTail(middleRow)];
          final int bottomHorizontal = mChoices[0][sumTail(bottomRow)];
          final int middleBefore = (int) middleRow & mDigitMask;
          final int diagonal = mChoices[2][((int) (topTail >>> mBits) & mDigitMask) + middleBefore];
          final int antidiagonal = mChoices[3][((int) (bottomRow >>> mBits) & mDigitMask) + middleBefore];
          for (final int[] column : mColumns) {
            if (c >= 2 && (((topHorizontal & antidiagonal) & (1 << column[0])) == 0
              || (middleHorizontal & (1 << column[1])) == 0
              || ((bottomHorizontal & diagonal) & (1 << column[2])) == 0)) {
              continue;
            }
            final long tail = c + 1 == mWidth ? 0 : (topTail << mBits | column[0]) & mTailMask;
            final long middle = (middleRow << mBits | column[1]) & mRowMask;
            final long bottom = (bottomRow << mBits | column[2]) & mRowMask;
            next.merge(tail << (2 * mRowBits) | middle << mRowBits | bottom, e.getValue(), Z::add);
          }
        }
        counts = next;
      }
      return counts;
    }

    private void extend(final long top, final long middle, final long row, final int col, final Z count,
                        final Map<Long, Z> next) {
      if (col == mWidth) {
        next.merge(middle << mRowBits | row, count, Z::add);
        return;
      }
      int allowed = mChoices[1][digit(top, col) + digit(middle, col)];
      if (col >= 2) {
        allowed &= mChoices[0][sumTail(row)];
        allowed &= mChoices[2][digit(top, col - 2) + digit(middle, col - 1)];
      }
      if (col + 2 < mWidth) {
        allowed &= mChoices[3][digit(top, col + 2) + digit(middle, col + 1)];
      }
      for (int bits = allowed; bits != 0; bits &= bits - 1) {
        extend(top, middle, row << mBits | Integer.numberOfTrailingZeros(bits), col + 1, count, next);
      }
    }

    @Override
    protected Z computeNext() {
      if (++mHeight < 3) {
        return Z.valueOf(mAlphabet).pow((long) mWidth * mHeight);
      }
      if (mPairs == null) {
        mPairs = start();
      } else {
        final Map<Long, Z> next = new HashMap<>();
        for (final Map.Entry<Long, Z> e : mPairs.entrySet()) {
          final long pair = e.getKey();
          extend(pair >>> mRowBits, pair & mRowMask, 0, 0, e.getValue(), next);
        }
        mPairs = next;
      }
      Z count = Z.ZERO;
      for (final Z n : mPairs.values()) {
        count = count.add(n);
      }
      return count;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    if (width < 3 || 2L * mBits * (width + 1) >= Long.SIZE) {
      return super.matrixElement(n, k);
    }
    final boolean transpose = n < k;
    if (mStrip == null || mStrip.mWidth != width || mStrip.mTranspose != transpose) {
      mStrip = new Strip(width, transpose);
    }
    return mStrip.a(Math.max(n, k));
  }
}
