package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A089052 Triangle read by rows: T(n,k) (n &gt;= 0, 0 &lt;= k &lt;= n) = number of partitions of n into exactly k powers of 2.
 * @author Gregory Morse
 */
public class A089052 extends BaseTriangle {
  private final A089053 mCounts = new A089053();

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.triangleElement(n, k);
  }
}
