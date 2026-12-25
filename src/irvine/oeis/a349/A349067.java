package irvine.oeis.a349;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349067 a(n) = H(3*n, n), where H(n,x) is n-th Hermite polynomial.
 * @author Gregory Morse
 */
public class A349067 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return OrthogonalPolynomialValues.hermite(3 * mN, 1L * mN);
  }
}
