package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009665;
import irvine.oeis.gf.EgfSequence;

/**
 * A024300 Expansion of tan(sin(x))*sin(x)/2.
 * @author Sean A. Irvine
 */
public class A024300 extends EgfSequence {

  /** Construct the sequence. */
  public A024300() {
    super(0, 2, SQ.multiply(new A009665().s(), Q.HALF));
  }
}
