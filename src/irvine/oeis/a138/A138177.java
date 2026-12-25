package irvine.oeis.a138;

import irvine.math.partition.BoundedTableauCounts;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A138177 Triangle T(n,k) read by rows: number of k X k symmetric matrices with nonnegative integer entries and without zero rows or columns such that sum of all entries is equal to n, n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A138177 extends BaseTriangle {
  private final BoundedTableauCounts mCounts = new BoundedTableauCounts();

  /** Construct the sequence. */
  public A138177() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.surjective(n, k);
  }
}
