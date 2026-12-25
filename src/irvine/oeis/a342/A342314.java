package irvine.oeis.a342;

import irvine.math.polynomial.EulerPolynomials;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A342314 T(n, k) = [x^k] 2^n*(Euler(n, x/2) + Euler(n, x)), where Euler(n, x) are the Euler polynomials. Triangle read by rows, T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A342314 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    return EulerPolynomials.eulerPolynomial(n).coeff(k).multiply(Z.ONE.shiftLeft(n - k).add(Z.ONE.shiftLeft(n))).toZ();
  }
}
