package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009742;
import irvine.oeis.gf.EgfSequence;

/**
 * A024269 Expansion of tan(x)*sin(tan(x))/2.
 * @author Sean A. Irvine
 */
public class A024269 extends EgfSequence {

  /** Construct the sequence. */
  public A024269() {
    super(0, 2, SQ.multiply(new A009742().s(), Q.HALF));
  }
}
