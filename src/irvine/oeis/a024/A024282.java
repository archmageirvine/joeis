package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009833;
import irvine.oeis.gf.EgfSequence;

/**
 * A024282 Expansion of e.g.f. tanh(x)*sin(sin(x))/2, even powers only.
 * @author Sean A. Irvine
 */
public class A024282 extends EgfSequence {

  /** Construct the sequence. */
  public A024282() {
    super(0, 2, SQ.multiply(new A009833().s(), Q.HALF));
  }
}
