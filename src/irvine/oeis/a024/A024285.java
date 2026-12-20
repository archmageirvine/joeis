package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009795;
import irvine.oeis.gf.EgfSequence;

/**
 * A024285 Expansion of tanh(sin(x))*sin(x)/2.
 * @author Sean A. Irvine
 */
public class A024285 extends EgfSequence {

  /** Construct the sequence. */
  public A024285() {
    super(0, 2, SQ.multiply(new A009795().s(), Q.HALF));
  }
}
