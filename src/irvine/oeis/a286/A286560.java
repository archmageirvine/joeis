package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A286560 Compound filter (summands of A004001 &amp; summands of A005185): a(n) = P(A286541(n), A286559(n)), where P(n,k) is sequence A000027 used as a pairing function, with a(1) = a(2) = 0.
 * @author Gregory Morse
 */
public class A286560 extends Sequence1 {

  private final A286541 mH = new A286541();
  private final A286559 mQ = new A286559();

  @Override
  public Z next() {
    final Z h = mH.next();
    final Z q = mQ.next();
    return h.isZero() ? Z.ZERO : A286559.pair(h, q);
  }
}
