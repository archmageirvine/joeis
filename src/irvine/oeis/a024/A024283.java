package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009764;
import irvine.oeis.gf.EgfSequence;

/**
 * A024283 E.g.f. (1/2) * tan(x)^2 (even powers only).
 * @author Sean A. Irvine
 */
public class A024283 extends EgfSequence {

  /** Construct the sequence. */
  public A024283() {
    super(0, 2, SQ.multiply(new A009764().s(), Q.HALF));
  }
}
