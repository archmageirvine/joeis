package irvine.oeis.a164;

import irvine.math.polynomial.ChebyshevPolynomials;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A164659 Denominators of coefficients of integrated Chebyshev polynomials T(n,x) (in increasing order of powers of x).
 * @author Gregory Morse
 */
public class A164659 extends Triangle {
  private final ChebyshevPolynomials mPolynomials = new ChebyshevPolynomials(1);

  @Override
  protected Z compute(final int n, final int k) {
    return new Q(mPolynomials.getValue(n).coeff(k), k + 1).den();
  }
}
