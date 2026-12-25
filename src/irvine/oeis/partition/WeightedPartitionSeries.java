package irvine.oeis.partition;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of the sum of geometrically weighted restricted partition series.
 * @author Gregory Morse
 */
public class WeightedPartitionSeries extends Sequence0 {
  private final Z mBase;
  private int mN = -1;
  private final MemoryFunctionInt3<Z> mCounts = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int m) {
      if (n == 0) {
        return Z.ONE;
      }
      if (k == 0) {
        return Z.ZERO;
      }
      if (k > n) {
        return get(n, n, m);
      }
      return get(n, k - 1, m).add(get(n - k, k, m).multiply(mBase.pow(m - k)));
    }
  };

  /**
   * Choose the base of the successive part weights.
   * @param base weighting base
   */
  protected WeightedPartitionSeries(final int base) {
    mBase = Z.valueOf(base);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int m = 0; m <= mN; ++m) {
      sum = sum.add(mCounts.get(mN - m, m, m));
    }
    return sum;
  }
}
