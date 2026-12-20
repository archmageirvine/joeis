package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009468;
import irvine.oeis.gf.EgfSequence;

/**
 * A024334 Expansion of e.g.f.: sin(log(1+x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024334 extends EgfSequence {

  /** Construct the sequence. */
  public A024334() {
    super(0, SQ.multiply(new A009468().s(), Q.HALF));
  }
}
