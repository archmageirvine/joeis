package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009666;
import irvine.oeis.gf.EgfSequence;

/**
 * A024246 Expansion of tan(sin(x))*sinh(x)/2.
 * @author Sean A. Irvine
 */
public class A024246 extends EgfSequence {

  /** Construct the sequence. */
  public A024246() {
    super(0, 2, SQ.multiply(new A009666().s(), Q.HALF));
  }
}
