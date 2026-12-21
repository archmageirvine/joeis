package irvine.oeis.a270;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A270744 (r,1)-greedy sequence, where r(k) = 1/phi^k, where phi = golden ratio.
 * @author Gregory Morse
 */
public class A270744 extends Sequence1 {

  private Q mP = Q.ONE;
  private Q mQ = Q.ZERO;
  private long mN = 0;

  protected long numerator(final long n) {
    return 1;
  }

  @Override
  public Z next() {
    // Scale the unspent amount by phi^n, retaining p + q*phi exactly
    // so that equality at an integer is distinguishable from a near miss.
    final Q p = mQ;
    mQ = mP.add(mQ);
    final long r = numerator(++mN);
    final Z a = mQ.isZero()
      ? new Q(r).divide(p).floor().add(1)
      : A270746.strictCeiling(CR.valueOf(r).divide(CR.valueOf(p).add(CR.PHI.multiply(mQ))));
    mP = p.subtract(new Q(r, a));
    return a;
  }
}
