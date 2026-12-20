package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009835;
import irvine.oeis.gf.EgfSequence;

/**
 * A024228 Expansion of tanh(x)*tan(sin(x))/2.
 * @author Sean A. Irvine
 */
public class A024228 extends EgfSequence {

  /** Construct the sequence. */
  public A024228() {
    super(0, 2, SQ.multiply(new A009835().s(), Q.HALF));
  }
}
