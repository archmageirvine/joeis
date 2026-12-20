package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009673;
import irvine.oeis.gf.EgfSequence;

/**
 * A024244 Expansion of tan(sin(x)*x)/2.
 * @author Sean A. Irvine
 */
public class A024244 extends EgfSequence {

  /** Construct the sequence. */
  public A024244() {
    super(0, 2, SQ.multiply(new A009673().s(), Q.HALF));
  }
}
