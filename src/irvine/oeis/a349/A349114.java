package irvine.oeis.a349;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349114 a(n) = 4^n * P(n, 2*n), where P(n, x) is n-th Legendre polynomial.
 * @author Gregory Morse
 */
public class A349114 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return OrthogonalPolynomialValues.legendre(1 * mN, 2L * mN, 2L * mN);
  }
}
