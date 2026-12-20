package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009547;
import irvine.oeis.gf.EgfSequence;

/**
 * A024230 Expansion of e.g.f. sin(x)*sin(sinh(x))/2 (even powers only).
 * @author Sean A. Irvine
 */
public class A024230 extends EgfSequence {

  /** Construct the sequence. */
  public A024230() {
    super(0, 2, SQ.multiply(new A009547().s(), Q.HALF));
  }
}
