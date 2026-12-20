package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009396;
import irvine.oeis.gf.EgfSequence;

/**
 * A024298 Expansion of log(1+tanh(x)*sin(x))/2.
 * @author Sean A. Irvine
 */
public class A024298 extends EgfSequence {

  /** Construct the sequence. */
  public A024298() {
    super(0, 2, SQ.multiply(new A009396().s(), Q.HALF));
  }
}
