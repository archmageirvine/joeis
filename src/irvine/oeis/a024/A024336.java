package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009655;
import irvine.oeis.gf.EgfSequence;

/**
 * A024336 Expansion of e.g.f.: tan(log(1+x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024336 extends EgfSequence {

  /** Construct the sequence. */
  public A024336() {
    super(0, SQ.multiply(new A009655().s(), Q.HALF));
  }
}
