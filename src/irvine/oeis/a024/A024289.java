package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009700;
import irvine.oeis.gf.EgfSequence;

/**
 * A024289 Expansion of e.g.f. of tan(tan(x))*x/2 (even powers only).
 * @author Sean A. Irvine
 */
public class A024289 extends EgfSequence {

  /** Construct the sequence. */
  public A024289() {
    super(0, 2, SQ.multiply(new A009700().s(), Q.HALF));
  }
}
