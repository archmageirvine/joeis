package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009675;
import irvine.oeis.gf.EgfSequence;

/**
 * A024264 Expansion of tan(sin(x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024264 extends EgfSequence {

  /** Construct the sequence. */
  public A024264() {
    super(0, 2, SQ.multiply(new A009675().s(), Q.HALF));
  }
}
