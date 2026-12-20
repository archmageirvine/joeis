package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009478;
import irvine.oeis.gf.EgfSequence;

/**
 * A024253 Expansion of sin(sin(x))*x/2.
 * @author Sean A. Irvine
 */
public class A024253 extends EgfSequence {

  /** Construct the sequence. */
  public A024253() {
    super(0, 2, SQ.multiply(new A009478().s(), Q.HALF));
  }
}
