package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009836;
import irvine.oeis.gf.EgfSequence;

/**
 * A024266 Expansion of tanh(x)*tan(tan(x))/2.
 * @author Sean A. Irvine
 */
public class A024266 extends EgfSequence {

  /** Construct the sequence. */
  public A024266() {
    super(0, 2, SQ.multiply(new A009836().s(), Q.HALF));
  }
}
