package irvine.oeis.a349;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349113 a(n) = 8^n * P(3*n, n), where P(n, x) is n-th Legendre polynomial.
 * @author Gregory Morse
 */
public class A349113 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return OrthogonalPolynomialValues.legendre(3 * mN, 1L * mN, 3L * mN);
  }
}
