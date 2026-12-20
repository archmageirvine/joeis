package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009399;
import irvine.oeis.gf.EgfSequence;

/**
 * A024295 Expansion of log(1+tanh(x)*x)/2.
 * @author Sean A. Irvine
 */
public class A024295 extends EgfSequence {

  /** Construct the sequence. */
  public A024295() {
    super(0, 2, SQ.multiply(new A009399().s(), Q.HALF));
  }
}
