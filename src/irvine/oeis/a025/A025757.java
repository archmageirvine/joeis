package irvine.oeis.a025;

import irvine.math.q.Q;
import irvine.oeis.gf.GfSequence;

/**
 * A025757 4th-order Vatalan numbers (generalization of Catalan numbers).
 * @author Sean A. Irvine
 */
public class A025757 extends GfSequence {

  /** Construct the sequence. */
  public A025757() {
    super(0, SQ.divide(SQ.monomial(new Q(4), 0), SQ.add(SQ.monomial(new Q(3), 0), SQ.powE(SQ.oneMinusXToTheN(new Q(16), 1), new Q(1, 4)))));
  }
}
