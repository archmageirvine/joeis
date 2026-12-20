package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009744;
import irvine.oeis.gf.EgfSequence;

/**
 * A024235 Expansion of e.g.f. tan(x)*sin(x)/2 (even powers only).
 * @author Sean A. Irvine
 */
public class A024235 extends EgfSequence {

  /** Construct the sequence. */
  public A024235() {
    super(0, 2, SQ.multiply(new A009744().s(), Q.HALF));
  }
}
