package irvine.oeis.a349;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349077 a(n) = 4^n * P(2*n, n), where P(n, x) is n-th Legendre polynomial.
 * @author Gregory Morse
 */
public class A349077 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return OrthogonalPolynomialValues.legendre(2 * mN, 1L * mN, 2L * mN);
  }
}
