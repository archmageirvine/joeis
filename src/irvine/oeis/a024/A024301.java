package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009548;
import irvine.oeis.gf.EgfSequence;

/**
 * A024301 E.g.f.: sin(x)*sin(tan(x))/2 (even powers only).
 * @author Sean A. Irvine
 */
public class A024301 extends EgfSequence {

  /** Construct the sequence. */
  public A024301() {
    super(0, 2, SQ.multiply(new A009548().s(), Q.HALF));
  }
}
