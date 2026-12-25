package irvine.oeis.a349;

import irvine.math.polynomial.OrthogonalPolynomialValues;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349069 a(n) = H(n, 3*n), where H(n,x) is n-th Hermite polynomial.
 * @author Gregory Morse
 */
public class A349069 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return OrthogonalPolynomialValues.hermite(1 * mN, 3L * mN);
  }
}
