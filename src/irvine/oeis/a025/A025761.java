package irvine.oeis.a025;

import irvine.math.q.Q;
import irvine.oeis.gf.GfSequence;

/**
 * A025761 8th-order Vatalan numbers (generalization of Catalan numbers).
 * @author Sean A. Irvine
 */
public class A025761 extends GfSequence {

  /** Construct the sequence. */
  public A025761() {
    super(0, SQ.divide(SQ.monomial(Q.EIGHT, 0), SQ.add(SQ.monomial(Q.SEVEN, 0), SQ.powE(SQ.oneMinusXToTheN(new Q(64), 1), new Q(1, 8)))));
  }
}
