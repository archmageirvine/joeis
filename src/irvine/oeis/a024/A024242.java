package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009796;
import irvine.oeis.gf.EgfSequence;

/**
 * A024242 Expansion of tanh(sin(x))*tan(x)/2.
 * @author Sean A. Irvine
 */
public class A024242 extends EgfSequence {

  /** Construct the sequence. */
  public A024242() {
    super(0, 2, SQ.multiply(new A009796().s(), Q.HALF));
  }
}
