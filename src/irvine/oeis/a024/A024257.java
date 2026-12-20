package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009817;
import irvine.oeis.gf.EgfSequence;

/**
 * A024257 Expansion of tanh(tan(x)*x)/2.
 * @author Sean A. Irvine
 */
public class A024257 extends EgfSequence {

  /** Construct the sequence. */
  public A024257() {
    super(0, 2, SQ.multiply(new A009817().s(), Q.HALF));
  }
}
