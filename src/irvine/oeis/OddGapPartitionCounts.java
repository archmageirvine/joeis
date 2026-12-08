package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts of partitions with odd adjacent gaps and fixed parity of the minimum.
 * @author Gregory Morse
 */
public final class OddGapPartitionCounts {

  private final int mMinimum;
  private Z[] mCounts = {Z.ZERO};

  /**
   * Construct the counter.
   * @param minimum 1 for an odd minimum, or 2 for an even minimum
   */
  public OddGapPartitionCounts(final int minimum) {
    mMinimum = minimum;
  }

  private Z[] counts(final int n) {
    final Z[] result = new Z[n + 1];
    final Z[] p = new Z[n / 2 + 1];
    Arrays.fill(result, Z.ZERO);
    Arrays.fill(p, Z.ZERO);
    p[0] = Z.ONE;
    for (int k = 1; ; ++k) {
      final long base = (long) k * mMinimum + (long) k * (k - 1) / 2;
      if (base > n) {
        break;
      }
      // Each extra pair of units in the minimum or a gap contributes 2*j.
      final int limit = (n - (int) base) / 2;
      for (int j = k; j <= limit; ++j) {
        p[j] = p[j].add(p[j - k]);
      }
      for (int j = 0; j <= limit; ++j) {
        final int sum = (int) base + 2 * j;
        result[sum] = result[sum].add(p[j]);
      }
    }
    return result;
  }

  /**
   * Count nonempty partitions of the specified size.
   * @param n total size
   * @return the count
   */
  public Z a(final long n) {
    if (n >= mCounts.length) {
      mCounts = counts(Math.max(Math.toIntExact(n), Math.multiplyExact(2, mCounts.length - 1)));
    }
    return mCounts[Math.toIntExact(n)];
  }
}
