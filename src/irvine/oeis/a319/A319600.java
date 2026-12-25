package irvine.oeis.a319;

import irvine.math.partition.PlanePartitionLayers;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A319600 Number T(n,k) of plane partitions of n into parts of exactly k sorts; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A319600 extends BaseTriangle {
  private final PlanePartitionLayers mCounts = new PlanePartitionLayers();

  /** Construct the sequence. */
  public A319600() {
    super(0, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Z term = Binomial.binomial(k, j).multiply(mCounts.colored(n, j));
      sum = sum.signedAdd(((k - j) & 1) == 0, term);
    }
    return sum;
  }
}
