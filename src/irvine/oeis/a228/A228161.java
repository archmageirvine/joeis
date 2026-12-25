package irvine.oeis.a228;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A228161 Number triangle associated to Chebyshev polynomials of the second kind.
 * @author Gregory Morse
 */
public class A228161 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    return OrthogonalPolynomialValues.chebyshev(n - k, k, true);
  }
}
