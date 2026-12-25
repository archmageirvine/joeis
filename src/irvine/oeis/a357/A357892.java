package irvine.oeis.a357;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A357892 T(n,k) are the values of a variant of the Chebyshev polynomials P(n,x) of order n evaluated at x = k, where T(n,k), n &gt;= 0, k &lt;= n is a triangle read by rows. P(0,x) = 1, P(1,x) = x, P(n,x) = x*P(n-1,x) - P(n-2,x).
 * @author Gregory Morse
 */
public class A357892 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    return OrthogonalPolynomialValues.dilatedSecond(n, k);
  }
}
