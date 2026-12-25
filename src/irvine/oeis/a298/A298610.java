package irvine.oeis.a298;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A298610 Triangle read by rows, the unsigned coefficients of G(n, n, x/2) where G(n,a,x) denotes the n-th Gegenbauer polynomial, T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A298610 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    return (n - k & 1) != 0 ? Z.ZERO : n == 0 ? Z.ONE : Binomial.binomial(n + (n + k) / 2 - 1, (n - k) / 2).multiply(Binomial.binomial(n + k - 1, k));
  }
}
