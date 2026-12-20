package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009423;
import irvine.oeis.gf.EgfSequence;

/**
 * A024331 Expansion of log(1+x)*log(1+tanh(x))/2.
 * @author Sean A. Irvine
 */
public class A024331 extends EgfSequence {

  /** Construct the sequence. */
  public A024331() {
    super(0, SQ.multiply(new A009423().s(), Q.HALF));
  }
}
