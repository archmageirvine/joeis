package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.polynomial.LaguerrePolynomials;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A343890 Coefficient triangle of generalized Laguerre polynomials n!*L(n,n+1,x) (rising powers of x).
 * @author Gregory Morse
 */
public class A343890 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    return LaguerrePolynomials.p(n + 1, n).coeff(k).multiply(Functions.FACTORIAL.z(n)).toZ();
  }
}
