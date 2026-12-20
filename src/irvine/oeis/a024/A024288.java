package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009397;
import irvine.oeis.gf.EgfSequence;

/**
 * A024288 Expansion of log(1+tanh(x)*sinh(x))/2.
 * @author Sean A. Irvine
 */
public class A024288 extends EgfSequence {

  /** Construct the sequence. */
  public A024288() {
    super(0, 2, SQ.multiply(new A009397().s(), Q.HALF));
  }
}
