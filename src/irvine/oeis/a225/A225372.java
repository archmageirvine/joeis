package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A225372 Triangle read by rows: T(n,k) (1 &lt;= k &lt;= n) given by T(n, 1) = T(n,n) = 1, otherwise T(n, k) = (m*n-m*k+1)*T(n-1,k-1) + (m*k-m+1)*T(n-1,k), where m = -2.
 * @author Gregory Morse
 */
public class A225372 extends Triangle {

  /** Construct the sequence. */
  public A225372() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.ONE : get(n - 1, k - 1).multiply(1 - 2L * (n - k)).add(get(n - 1, k).multiply(1 - 2L * k));
  }
}
