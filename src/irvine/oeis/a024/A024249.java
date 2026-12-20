package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009812;
import irvine.oeis.gf.EgfSequence;

/**
 * A024249 Expansion of tanh(tan(x))*tan(x)/2.
 * @author Sean A. Irvine
 */
public class A024249 extends EgfSequence {

  /** Construct the sequence. */
  public A024249() {
    super(0, 2, SQ.multiply(new A009812().s(), Q.HALF));
  }
}
