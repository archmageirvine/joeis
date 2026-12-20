package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009549;
import irvine.oeis.gf.EgfSequence;

/**
 * A024284 Expansion of sin(x)*sin(tanh(x))/2.
 * @author Sean A. Irvine
 */
public class A024284 extends EgfSequence {

  /** Construct the sequence. */
  public A024284() {
    super(0, 2, SQ.multiply(new A009549().s(), Q.HALF));
  }
}
