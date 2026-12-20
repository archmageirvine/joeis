package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009741;
import irvine.oeis.gf.EgfSequence;

/**
 * A024250 Expansion of tan(x)*sin(sinh(x))/2.
 * @author Sean A. Irvine
 */
public class A024250 extends EgfSequence {

  /** Construct the sequence. */
  public A024250() {
    super(0, 2, SQ.multiply(new A009741().s(), Q.HALF));
  }
}
