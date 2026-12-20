package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403414 allocated for Firdous Ahmad Mala.
 * @author Sean A. Irvine
 */
public class A403414 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    return Binomial.binomial(mN, 2).shiftLeft(mN * (mN + 1) / 2);
  }
}
