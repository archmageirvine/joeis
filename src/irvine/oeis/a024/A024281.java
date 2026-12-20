package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009518;
import irvine.oeis.gf.EgfSequence;

/**
 * A024281 Expansion of sin(tan(x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024281 extends EgfSequence {

  /** Construct the sequence. */
  public A024281() {
    super(0, 2, SQ.multiply(new A009518().s(), Q.HALF));
  }
}
