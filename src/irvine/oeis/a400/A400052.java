package irvine.oeis.a400;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400052 allocated for Dmytro Dmytryshyn.
 * @author Sean A. Irvine
 */
public class A400052 extends Sequence1 {

  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long k) {
    return Z.NEG_ONE.pow(n).multiply(Binomial.binomial(new Q(Z.ONE, Z.ONE.shiftLeft(k + 1)), n + 1).multiply(Z.ONE.shiftLeft((k + 2) * (n + 1) - 1)).toZ());
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mN - mM, mM);
  }
}
