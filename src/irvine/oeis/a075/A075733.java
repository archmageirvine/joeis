package irvine.oeis.a075;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A075733 Array of coefficients in Zagier's polynomials P_(n,0)(x).
 * @author Sean A. Irvine
 */
public class A075733 extends Sequence1 {

  private long mN = 0;
  private long mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    // Coefficients of T_n(1 - 2x).
    final Z c = Binomial.binomial(mN + mK, 2 * mK).shiftLeft(2 * mK).multiply(mN).divide(mN + mK);
    return (mK & 1) == 0 ? c : c.negate();
  }
}
