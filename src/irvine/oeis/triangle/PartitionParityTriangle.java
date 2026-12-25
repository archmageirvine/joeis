package irvine.oeis.triangle;

import irvine.math.MemoryFunction1;
import irvine.math.z.Z;
import irvine.oeis.a008.A008284;

/**
 * Counts parts of specified parity in partitions of constrained length.
 * @author Gregory Morse
 */
public class PartitionParityTriangle extends CompletedRowTriangle {

  private final A008284 mPartitions = new A008284();
  private final boolean mEven;
  private final boolean mCumulative;
  private final MemoryFunction1<Z[]> mOdds = new MemoryFunction1<>() {
    @Override
    protected Z[] compute(final int n) {
      final Z[] counts = new Z[n + 1];
      counts[0] = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        // Remove one part 1, or subtract 1 from every part. The
        // second operation interchanges odd and even parts.
        counts[k] = odd(n - 1, k - 1).add(partitions(n - 1, k - 1))
          .add(partitions(n - k, k).multiply(k)).subtract(odd(n - k, k));
      }
      return counts;
    }
  };

  /**
   * Construct the triangle.
   * @param even count the even rather than odd parts
   * @param cumulative count at most k rather than exactly k parts
   */
  protected PartitionParityTriangle(final boolean even, final boolean cumulative) {
    setOffset(1);
    mEven = even;
    mCumulative = cumulative;
  }

  private Z partitions(final int n, final int k) {
    return k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : (n < k ? Z.ZERO : mPartitions.a(n, k));
  }

  private Z odd(final int n, final int k) {
    return n < k ? Z.ZERO : mOdds.get(n)[k];
  }

  @Override
  protected Z[] computeRow(final int index) {
    final int n = index + 1;
    final Z[] row = new Z[n];
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final Z odd = odd(n, k);
      final Z count = mEven ? partitions(n, k).multiply(k).subtract(odd) : odd;
      sum = sum.add(count);
      row[k - 1] = mCumulative ? sum : count;
    }
    return row;
  }
}
