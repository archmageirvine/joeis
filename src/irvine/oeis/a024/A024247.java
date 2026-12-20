package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009627;
import irvine.oeis.gf.EgfSequence;

/**
 * A024247 Expansion of e.g.f. sinh(x)*sin(tan(x))/2, even powers only.
 * @author Sean A. Irvine
 */
public class A024247 extends EgfSequence {

  /** Construct the sequence. */
  public A024247() {
    super(0, 2, SQ.multiply(new A009627().s(), Q.HALF));
  }
}
