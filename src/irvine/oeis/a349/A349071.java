package irvine.oeis.a349;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349071 a(n) = T(n, 2*n), where T(n, x) is the Chebyshev polynomial of the first kind.
 * @author Gregory Morse
 */
public class A349071 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return OrthogonalPolynomialValues.chebyshev(1 * mN, 2L * mN, false);
  }
}
