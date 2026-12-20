package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009819;
import irvine.oeis.gf.EgfSequence;

/**
 * A024280 Expansion of tanh(tan(x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024280 extends EgfSequence {

  /** Construct the sequence. */
  public A024280() {
    super(0, 2, SQ.multiply(new A009819().s(), Q.HALF));
  }
}
