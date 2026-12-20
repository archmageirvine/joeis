package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009816;
import irvine.oeis.gf.EgfSequence;

/**
 * A024268 Expansion of tanh(tan(x)*sinh(x))/2.
 * @author Sean A. Irvine
 */
public class A024268 extends EgfSequence {

  /** Construct the sequence. */
  public A024268() {
    super(0, 2, SQ.multiply(new A009816().s(), Q.HALF));
  }
}
