package irvine.oeis.a349;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349070 a(n) = T(3*n, n), where T(n, x) is the Chebyshev polynomial of the first kind.
 * @author Gregory Morse
 */
public class A349070 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return OrthogonalPolynomialValues.chebyshev(3 * mN, 1L * mN, false);
  }
}
