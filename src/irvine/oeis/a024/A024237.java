package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009484;
import irvine.oeis.gf.EgfSequence;

/**
 * A024237 Expansion of sin(sin(x)*x)/2.
 * @author Sean A. Irvine
 */
public class A024237 extends EgfSequence {

  /** Construct the sequence. */
  public A024237() {
    super(0, 2, SQ.multiply(new A009484().s(), Q.HALF));
  }
}
