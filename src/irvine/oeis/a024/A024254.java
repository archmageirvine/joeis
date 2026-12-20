package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009486;
import irvine.oeis.gf.EgfSequence;

/**
 * A024254 Expansion of sin(sin(x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024254 extends EgfSequence {

  /** Construct the sequence. */
  public A024254() {
    super(0, 2, SQ.multiply(new A009486().s(), Q.HALF));
  }
}
