package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009801;
import irvine.oeis.gf.EgfSequence;

/**
 * A024262 Expansion of tanh(sin(x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024262 extends EgfSequence {

  /** Construct the sequence. */
  public A024262() {
    super(0, 2, SQ.multiply(new A009801().s(), Q.HALF));
  }
}
