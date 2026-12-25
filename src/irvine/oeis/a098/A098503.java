package irvine.oeis.a098;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A098503 Triangle T(n,k) by rows: coefficient [x^(n-k)] of 2^n * n! *L(n,1/2,x), with L the generalized Laguerre polynomials in the Abramowitz-Stegun normalization.
 * @author Gregory Morse
 */
public class A098503 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    return OrthogonalPolynomialValues.scaledLaguerre(n, n - k, 1);
  }
}
