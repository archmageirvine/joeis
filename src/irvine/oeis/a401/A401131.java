package irvine.oeis.a401;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A401131 Least number of people such that the probability of all having distinct birthdays is at most 1/n (in a common year of 365 days, omitting those born on February 29).
 * @author Sean A. Irvine
 */
public class A401131 extends Sequence1 {

  private long mN = 0;
  private long mI = 0;
  private Q mProd = Q.ONE;

  @Override
  public Z next() {
    final Q t = new Q(1, ++mN);
    while (mProd.compareTo(t) > 0) {
      mProd = mProd.multiply(new Q(365 - ++mI, 365));
    }
    return Z.valueOf(mI + 1);
  }
}
