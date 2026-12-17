package irvine.oeis.a025;

import irvine.math.q.Q;
import irvine.oeis.gf.GfSequence;

/**
 * A025758 5th-order Vatalan numbers (generalization of Catalan numbers).
 * @author Sean A. Irvine
 */
public class A025758 extends GfSequence {

  /** Construct the sequence. */
  public A025758() {
    super(0, SQ.divide(SQ.monomial(new Q(5), 0), SQ.add(SQ.monomial(new Q(4), 0), SQ.powE(SQ.oneMinusXToTheN(new Q(25), 1), new Q(1, 5)))));
  }
}
