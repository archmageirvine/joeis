package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Words in which each window contains its arithmetic mean.
 * @author Gregory Morse
 */
public class MeanLetterWindows extends Sequence1 {

  private final int mWidth;
  private final int[] mWord;
  private int mN = 0;
  private long[] mCounts = new long[0];
  private Z[] mSpans;

  /**
   * Construct the sequence.
   * @param width number of letters in each window
   * @param windows number of windows
   */
  protected MeanLetterWindows(final int width, final int windows) {
    mWidth = width;
    mWord = new int[width + windows - 1];
  }

  private void append(final int pos, final int lo, final int hi, final long sum, final long x) {
    if (x > lo + (long) mCounts.length - 1 || x < hi - (long) mCounts.length + 1) {
      return;
    }
    mWord[pos] = (int) x;
    search(pos + 1, Math.min(lo, (int) x), Math.max(hi, (int) x), sum + x - mWord[pos + 1 - mWidth]);
  }

  private void search(final int pos, final int lo, final int hi, final long sum) {
    if (pos == mWord.length) {
      final int span = hi - lo;
      if (++mCounts[span] == Long.MAX_VALUE) {
        mSpans[span] = mSpans[span].add(Long.MAX_VALUE);
        mCounts[span] = 0;
      }
    } else if (pos < mWidth - 1) {
      // Start at zero and use reflection to make the first nonzero letter positive.
      for (int k = hi == 0 ? 0 : hi - mCounts.length + 1; k < lo + mCounts.length; ++k) {
        mWord[pos] = k;
        search(pos + 1, Math.min(lo, k), Math.max(hi, k), sum + k);
      }
    } else {
      // Either the new letter is the mean or one of the previous letters is.
      if (sum % (mWidth - 1) == 0) {
        append(pos, lo, hi, sum, sum / (mWidth - 1));
      }
      for (int i = pos + 1 - mWidth; i < pos; ++i) {
        final int y = mWord[i];
        if ((long) (mWidth - 1) * y != sum && first(pos + 1 - mWidth, i)) {
          append(pos, lo, hi, sum, (long) mWidth * y - sum);
        }
      }
    }
  }

  private boolean first(final int start, final int i) {
    for (int j = start; j < i; ++j) {
      if (mWord[j] == mWord[i]) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      // Count all spans in one traversal, amortizing over successive alphabets.
      final int size = mN + (mN + 1) / 2 + 1;
      mCounts = new long[size];
      mSpans = new Z[size];
      Arrays.fill(mSpans, Z.ZERO);
      search(1, 0, 0, 0);
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(mSpans[k].add(mCounts[k]).multiply(mN + 1L - k));
    }
    return sum.multiply2().add(mN + 1L);
  }
}
