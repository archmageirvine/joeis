package irvine.oeis.a105;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A105952 (2n)-th Legendre polynomial P_{2n}(x), evaluated at x = 2n-1. Here the Legendre polynomials are normalized so that P_{n}(1) = 1.
 * @author Gregory Morse
 */
public class A105952 extends Sequence1 {
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return OrthogonalPolynomialValues.legendre(2 * mN, 2L * mN - 1, 0);
  }
}
