package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A156139 Triangle T(n,k) = (2*n-k-1)*T(n-1,k-1) + (k+1)*T(n-1,k), with T(n,1) = T(n,n) = 1, 1 &lt;= k &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A156139 extends Triangle {

  /** Construct the sequence. */
  public A156139() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.ONE : get(n - 1, k - 1).multiply(2L * n - k).add(get(n - 1, k).multiply(k + 2));
  }
}
