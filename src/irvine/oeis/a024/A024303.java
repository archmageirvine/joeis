package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009718;
import irvine.oeis.gf.EgfSequence;

/**
 * A024303 Expansion of tan(tanh(x))*x/2.
 * @author Sean A. Irvine
 */
public class A024303 extends EgfSequence {

  /** Construct the sequence. */
  public A024303() {
    super(0, 2, SQ.multiply(new A009718().s(), Q.HALF));
  }
}
