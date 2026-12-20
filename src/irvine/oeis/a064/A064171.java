package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A064171 a(1) = 1; a(n+1) = product of numerator and denominator of the continued fraction, [a(1); a(2), a(3),..., a(n)].
 * @author Sean A. Irvine
 */
public class A064171 extends Sequence1 {

  private Z mP = Z.ONE;
  private Z mQ = Z.ZERO;
  private Z mPrevP = Z.ZERO;
  private Z mPrevQ = Z.ONE;

  @Override
  public Z next() {
    final Z a = mQ.isZero() ? Z.ONE : mP.multiply(mQ);
    final Z p = a.multiply(mP).add(mPrevP);
    final Z q = a.multiply(mQ).add(mPrevQ);
    mPrevP = mP;
    mPrevQ = mQ;
    mP = p;
    mQ = q;
    return a;
  }
}
