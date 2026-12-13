package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts short zero-sum words with bounded differences by eliminating the final two letters.
 * @author Gregory Morse
 */
public class ShortBoundedDifferenceWords extends AbstractSequence {

  private final int mLength;
  private final int mOrder;
  private final int[][] mDifference;
  private final List<int[]> mClosing = new ArrayList<>();
  private final int[] mPrefix;
  private int mN = 0;

  /**
   * Construct the counts of fixed-length words with letters and differences in -n..n.
   * @param length length of the word
   * @param order maximum difference order
   */
  public ShortBoundedDifferenceWords(final int length, final int order) {
    super(1);
    if (length < 2 || order < 1 || order >= length) {
      throw new IllegalArgumentException();
    }
    mLength = length;
    mOrder = order;
    mPrefix = new int[length - 2];
    mDifference = new int[order + 1][];
    for (int d = 0; d <= order; ++d) {
      mDifference[d] = new int[d + 1];
      for (int j = 0; j <= d; ++j) {
        mDifference[d][j] = Math.toIntExact(Functions.BINOMIAL.l(d, j)) * ((j & 1) == 0 ? 1 : -1);
      }
      for (int end = Math.max(d, length - 2); end < length; ++end) {
        final int[] row = new int[length];
        for (int j = 0; j <= d; ++j) {
          row[end - j] = mDifference[d][j];
        }
        // The last letter is minus the sum of all the others.
        for (int i = 0; i + 1 < row.length; ++i) {
          row[i] -= row[length - 1];
        }
        if (row[length - 2] < 0) {
          for (int i = 0; i + 1 < row.length; ++i) {
            row[i] = -row[i];
          }
        }
        mClosing.add(row);
      }
    }
  }

  private long prefixRange(final int at, final long sum) {
    final long slack = (long) mN * (mLength - at - 1);
    long lo = Math.max(-mN, -slack - sum);
    long hi = Math.min(mN, slack - sum);
    for (int d = 1; d <= Math.min(at, mOrder); ++d) {
      long s = 0;
      for (int j = 1; j <= d; ++j) {
        s += (long) mDifference[d][j] * mPrefix[at - j];
      }
      lo = Math.max(lo, -mN - s);
      hi = Math.min(hi, mN - s);
    }
    return lo > hi ? 1L << Integer.SIZE : lo << Integer.SIZE | hi & 0xFFFFFFFFL;
  }

  private long completions() {
    long lo = -mN;
    long hi = mN;
    for (final int[] row : mClosing) {
      long s = 0;
      for (int i = 0; i < mPrefix.length; ++i) {
        s += (long) row[i] * mPrefix[i];
      }
      final int coefficient = row[mPrefix.length];
      if (coefficient == 0) {
        if (Math.abs(s) > mN) {
          return 0;
        }
      } else {
        lo = Math.max(lo, -Math.floorDiv(mN + s, coefficient));
        hi = Math.min(hi, Math.floorDiv(mN - s, coefficient));
        if (lo > hi) {
          return 0;
        }
      }
    }
    return hi - lo + 1;
  }

  private long count(final int at, final long sum) {
    if (at == mPrefix.length) {
      return completions();
    }
    final long range = prefixRange(at, sum);
    long count = 0;
    for (long d = range >> Integer.SIZE; d <= (int) range; ++d) {
      mPrefix[at] = (int) d;
      count += count(at + 1, sum + d);
    }
    return count;
  }

  private Z countWide(final int at, final long sum) {
    if (at == mPrefix.length) {
      return Z.valueOf(completions());
    }
    final long range = prefixRange(at, sum);
    Z count = Z.ZERO;
    for (long d = range >> Integer.SIZE; d <= (int) range; ++d) {
      mPrefix[at] = (int) d;
      count = count.add(countWide(at + 1, sum + d));
    }
    return count;
  }

  @Override
  public Z next() {
    ++mN;
    // At most (2n+1)^(length-1) words before checking the differences.
    final long alphabet = 2L * mN + 1;
    return (long) (Long.SIZE - Long.numberOfLeadingZeros(alphabet)) * (mLength - 1) < Long.SIZE
      ? Z.valueOf(count(0, 0)) : countWide(0, 0);
  }
}
