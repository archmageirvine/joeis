package irvine.oeis.a349;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349074 a(n) = U(3*n, n), where U(n, x) is the Chebyshev polynomial of the second kind.
 * @author Gregory Morse
 */
public class A349074 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return OrthogonalPolynomialValues.chebyshev(3 * mN, 1L * mN, true);
  }
}
