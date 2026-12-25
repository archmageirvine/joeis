package irvine.oeis.a285;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A285270 a(n) = H_n(n), where H_n is the physicist's n-th Hermite polynomial.
 * @author Gregory Morse
 */
public class A285270 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return OrthogonalPolynomialValues.hermite(1 * mN, 1L * mN);
  }
}
