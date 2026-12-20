package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009683;
import irvine.oeis.gf.EgfSequence;

/**
 * A024274 Expansion of e.g.f. tan(sinh(x))*x/2 (even powers only).
 * @author Sean A. Irvine
 */
public class A024274 extends EgfSequence {

  /** Construct the sequence. */
  public A024274() {
    super(0, 2, SQ.multiply(new A009683().s(), Q.HALF));
  }
}
