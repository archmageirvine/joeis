package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000796;
import irvine.oeis.a001.A001113;

/**
 * A160036 Let p(n) denote the n-th digit of Pi, and let e(n) denote the n-th digit of e. Then define a(n) = abs(p(n)*e(n+1) - p(n+1)*e(n)).
 * @author Gregory Morse
 */
public class A160036 extends Sequence1 {

  private final A000796 mPi = new A000796();
  private final A001113 mE = new A001113();
  private Z mP = mPi.next();
  private Z mQ = mE.next();

  protected Z combine(final Z p, final Z q, final Z r, final Z s) {
    return p.multiply(s).subtract(q.multiply(r)).abs();
  }

  @Override
  public Z next() {
    final Z p = mP;
    final Z q = mQ;
    mP = mPi.next();
    mQ = mE.next();
    return combine(p, q, mP, mQ);
  }
}
