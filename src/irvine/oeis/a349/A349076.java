package irvine.oeis.a349;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349076 a(n) = U(n, 3*n), where U(n, x) is the Chebyshev polynomial of the second kind.
 * @author Gregory Morse
 */
public class A349076 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return OrthogonalPolynomialValues.chebyshev(1 * mN, 3L * mN, true);
  }
}
