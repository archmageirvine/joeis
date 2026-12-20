package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009745;
import irvine.oeis.gf.EgfSequence;

/**
 * A024251 Expansion of tan(x)*sinh(sin(x))/2.
 * @author Sean A. Irvine
 */
public class A024251 extends EgfSequence {

  /** Construct the sequence. */
  public A024251() {
    super(0, 2, SQ.multiply(new A009745().s(), Q.HALF));
  }
}
