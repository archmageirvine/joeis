package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A333142 Triangle read by rows: T(n, k) = qStirling1(n, k, q) for q = 2, with 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A333142 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ONE : get(n - 1, k - 1)
      .add(get(n - 1, k).multiply(Z.ONE.shiftLeft(n - 1).subtract(1)));
  }
}
