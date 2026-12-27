package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005185;

/**
 * A286559 Compound filter (the left &amp; right summand of Hofstadter Q-sequence): a(n) = P(Q(n-Q(n-1)), Q(n-Q(n-2))), where P(n,k) is sequence A000027 used as a pairing function, with a(1) = a(2) = 0.
 * @author Gregory Morse
 */
public class A286559 extends Sequence1 {

  private final DirectSequence mQ = new A005185();
  private long mN = 0;

  static Z pair(final Z x, final Z y) {
    final Z d = x.add(y).subtract(2);
    return d.multiply(d.add(1)).divide2().add(x);
  }

  @Override
  public Z next() {
    return ++mN <= 2 ? Z.ZERO : pair(mQ.a(mN - mQ.a(mN - 1).longValueExact()), mQ.a(mN - mQ.a(mN - 2).longValueExact()));
  }
}
