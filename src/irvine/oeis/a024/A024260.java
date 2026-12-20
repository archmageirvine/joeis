package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009682;
import irvine.oeis.gf.EgfSequence;

/**
 * A024260 Expansion of tan(sinh(x))*sin(x)/2.
 * @author Sean A. Irvine
 */
public class A024260 extends EgfSequence {

  /** Construct the sequence. */
  public A024260() {
    super(0, 2, SQ.multiply(new A009682().s(), Q.HALF));
  }
}
