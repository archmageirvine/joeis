package irvine.oeis.a403;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403138 allocated for Dmytro Dmytryshyn.
 * @author Sean A. Irvine
 */
public class A403138 extends Sequence0 {

  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long k) {
    return Rationals.SINGLETON.sum(0, n, j -> Binomial.binomial(new Q(1, 2 * k).add(j - 1), j).multiply(Binomial.binomial(new Q(1, k).add(n + j - 1), n - j)).multiply(Z.ONE.shiftLeft(2 * j)))
      .multiply(Z.valueOf(k).pow(2 * n))
      .toZ();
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
