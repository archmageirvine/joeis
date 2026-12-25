package irvine.oeis.a326;

import irvine.math.polynomial.EulerPolynomials;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A326480 T(n, k) = 2^n * n! * [x^k] [z^n] (4*exp(x*z))/(exp(z) + 1)^2, triangle read by rows, for 0 &lt;= k &lt;= n. Coefficients of Euler polynomials of order 2.
 * @author Gregory Morse
 */
public class A326480 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    final int m = n - k;
    Q sum = Q.ZERO;
    for (int j = 0; j <= m; ++j) {
      sum = sum.add(EulerPolynomials.eval(j, Q.ZERO).multiply(EulerPolynomials.eval(m - j, Q.ZERO))
        .multiply(Binomial.binomial(m, j)));
    }
    return sum.multiply(Binomial.binomial(n, k).shiftLeft(n)).toZ();
  }
}
