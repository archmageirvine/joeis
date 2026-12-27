package irvine.oeis.a025;

import irvine.math.q.Q;
import irvine.oeis.gf.GfSequence;

/**
 * A025759 6th-order Vatalan numbers (generalization of Catalan numbers).
 * @author Sean A. Irvine
 */
public class A025759 extends GfSequence {

  /** Construct the sequence. */
  public A025759() {
    super(0, SQ.divide(SQ.monomial(Q.SIX, 0), SQ.add(SQ.monomial(Q.FIVE, 0), SQ.powE(SQ.oneMinusXToTheN(new Q(36), 1), new Q(1, 6)))));
  }
}
