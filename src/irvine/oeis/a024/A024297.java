package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009750;
import irvine.oeis.gf.EgfSequence;

/**
 * A024297 Expansion of e.g.f. tan(x)*tan(tan(x))/2 (even powers only).
 * @author Sean A. Irvine
 */
public class A024297 extends EgfSequence {

  /** Construct the sequence. */
  public A024297() {
    super(0, 2, SQ.multiply(new A009750().s(), Q.HALF));
  }
}
