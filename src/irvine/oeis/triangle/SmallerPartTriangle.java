package irvine.oeis.triangle;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.Sequence1;
import irvine.oeis.a008.A008284;

/**
 * Distribution of the count or sum of the parts strictly below the largest.
 * @author Gregory Morse
 */
public class SmallerPartTriangle extends Sequence1 {

  private final boolean mWeighted;
  private final PartitionGapStatistics mGaps =
    new PartitionGapStatistics(PartitionGapStatistics.Gaps.UNRESTRICTED, PartitionGapStatistics.Weight.COUNT, 1, 1);
  private final A008284 mPartitions = new A008284();
  private int mN = 1;
  private int mK = 0;

  /**
   * Construct the triangle.
   * @param weighted true to record the sum rather than the number of smaller parts
   */
  protected SmallerPartTriangle(final boolean weighted) {
    mWeighted = weighted;
  }

  private Z weighted(final int n, final int k) {
    Z total = Z.ZERO;
    // The total contributed by the largest part is n-k, hence the
    // largest part is a divisor of n-k. Conjugate the smaller remainder.
    for (final Z d : Jaguar.factor(n - k).divisors()) {
      final int m = d.intValueExact();
      if (k == 0) {
        total = total.add(1);
      } else {
        for (int j = 1; j < m && j <= k; ++j) {
          total = total.add(mPartitions.a(k, j));
        }
      }
    }
    return total;
  }

  @Override
  public Z next() {
    final Z result = mWeighted ? weighted(mN, mK) : mGaps.byRange(mN, mK);
    if (++mK >= mN - 1) {
      mK = 0;
      ++mN;
    }
    return result;
  }
}
