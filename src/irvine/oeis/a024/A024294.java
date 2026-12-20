package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009699;
import irvine.oeis.gf.EgfSequence;

/**
 * A024294 Expansion of tan(tan(x))*sinh(x)/2.
 * @author Sean A. Irvine
 */
public class A024294 extends EgfSequence {

  /** Construct the sequence. */
  public A024294() {
    super(0, 2, SQ.multiply(new A009699().s(), Q.HALF));
  }
}
