package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009747;
import irvine.oeis.gf.EgfSequence;

/**
 * A024272 E.g.f. tan(x)*sinh(x)/2 (even powers only).
 * @author Sean A. Irvine
 */
public class A024272 extends EgfSequence {

  /** Construct the sequence. */
  public A024272() {
    super(0, 2, SQ.multiply(new A009747().s(), Q.HALF));
  }
}
