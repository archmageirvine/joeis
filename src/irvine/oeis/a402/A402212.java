package irvine.oeis.a402;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402212 allocated for Pietro Tiaraju Giavarina dos Santos.
 * @author Sean A. Irvine
 */
public class A402212 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Binomial.binomial(2 * ++mN - 2, mN - 1).pow(3).multiply(3 * mN - 2).divide(mN * mN);
  }
}
