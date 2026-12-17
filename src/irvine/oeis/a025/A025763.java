package irvine.oeis.a025;

import irvine.math.q.Q;
import irvine.oeis.gf.GfSequence;

/**
 * A025763 10th-order Vatalan numbers (generalization of Catalan numbers).
 * @author Sean A. Irvine
 */
public class A025763 extends GfSequence {

  /** Construct the sequence. */
  public A025763() {
    super(0, SQ.divide(SQ.monomial(new Q(10), 0), SQ.add(SQ.monomial(new Q(9), 0), SQ.powE(SQ.oneMinusXToTheN(new Q(100), 1), new Q(1, 10)))));
  }
}
