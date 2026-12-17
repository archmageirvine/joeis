package irvine.oeis.a025;

import irvine.math.q.Q;
import irvine.oeis.gf.GfSequence;

/**
 * A025762 9th-order Vatalan numbers (generalization of Catalan numbers).
 * @author Sean A. Irvine
 */
public class A025762 extends GfSequence {

  /** Construct the sequence. */
  public A025762() {
    super(0, SQ.divide(SQ.monomial(new Q(9), 0), SQ.add(SQ.monomial(new Q(8), 0), SQ.powE(SQ.oneMinusXToTheN(new Q(81), 1), new Q(1, 9)))));
  }
}
