package irvine.oeis.a191;

import irvine.math.partition.BoundedTableauCounts;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A191714 a(n,k) equals the number of semistandard Young tableaux with shape of a partition of n and maximal element &lt;= k.
 * @author Gregory Morse
 */
public class A191714 extends BaseTriangle {
  private final BoundedTableauCounts mCounts = new BoundedTableauCounts();

  /** Construct the sequence. */
  public A191714() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.get(n, k);
  }
}
