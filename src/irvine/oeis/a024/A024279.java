package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009706;
import irvine.oeis.gf.EgfSequence;

/**
 * A024279 Expansion of tan(tan(x)*sinh(x))/2.
 * @author Sean A. Irvine
 */
public class A024279 extends EgfSequence {

  /** Construct the sequence. */
  public A024279() {
    super(0, 2, SQ.multiply(new A009706().s(), Q.HALF));
  }
}
