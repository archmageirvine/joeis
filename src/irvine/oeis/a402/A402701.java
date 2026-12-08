package irvine.oeis.a402;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402701 allocated for Dmytro Dmytryshyn.
 * @author Sean A. Irvine
 */
public class A402701 extends Sequence0 {

  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long k) {
    return Rationals.SINGLETON.sum(0, n, j -> Binomial.binomial(new Q(-1, k), j).multiply(Binomial.binomial(new Q(1, k), n - j)).multiply(Z.valueOf(k * k + 1).pow(j))).abs().toZ();
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mN - mM, mM + 1);
  }
}
