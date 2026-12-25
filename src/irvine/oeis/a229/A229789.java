package irvine.oeis.a229;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A229789 Triangle T(n,k): the coefficient [x^(n-k)] of the polynomial 2^n*n!*L(n,3/2,x), where L is the generalized Laguerre Polynomial in the Abramowitz-Stegun normalization.
 * @author Gregory Morse
 */
public class A229789 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    return OrthogonalPolynomialValues.scaledLaguerre(n, n - k, 3);
  }
}
