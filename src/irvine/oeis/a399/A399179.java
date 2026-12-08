package irvine.oeis.a399;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A399179 allocated for Dmytro Dmytryshyn.
 * @author Sean A. Irvine
 */
public class A399179 extends Sequence0 {

  private static final Q NEG_HALF = Q.HALF.negate();
  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long k) {
    return Rationals.SINGLETON.sum(0, n + 1, j -> Binomial.binomial(Q.HALF, j).multiply(Binomial.binomial(NEG_HALF, n + 1 - j)).multiply(Z.valueOf(-(k + 3)).pow(j)).multiply(Z.valueOf(-(k - 1)).pow(n + 1 - j))).abs().toZ().divide2();
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mM, mN - mM);
  }
}
