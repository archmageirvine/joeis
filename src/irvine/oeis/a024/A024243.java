package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009800;
import irvine.oeis.gf.EgfSequence;

/**
 * A024243 Expansion of tanh(sin(x)*x)/2.
 * @author Sean A. Irvine
 */
public class A024243 extends EgfSequence {

  /** Construct the sequence. */
  public A024243() {
    super(0, 2, SQ.multiply(new A009800().s(), Q.HALF));
  }
}
