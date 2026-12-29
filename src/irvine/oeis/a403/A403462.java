package irvine.oeis.a403;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403462 allocated for Dmytro Dmytryshyn.
 * @author Sean A. Irvine
 */
public class A403462 extends Sequence0 {

  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long k) {
    return Binomial.binomial(new Q(k * n + n + 1, k), n).multiply(Z.valueOf(k).pow(2 * n)).divide(k * n + n + 1).toZ();
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mM, mN - mM + 1);
  }
}
