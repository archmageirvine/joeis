package irvine.oeis.a082;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A082649 Triangle of coefficients in expansion of sinh^2(n*x) in powers of sinh(x).
 * @author Sean A. Irvine
 */
public class A082649 extends Sequence1 {

  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (--mK <= 0) {
      mK = ++mN;
    }
    // Coefficient of sinh(x)^(2k) in (cosh(2nx) - 1)/2.
    return Binomial.binomial(mN + mK - 1, 2 * mK - 1).multiply(mN).shiftLeft(2L * (mK - 1)).divide(mK);
  }
}
