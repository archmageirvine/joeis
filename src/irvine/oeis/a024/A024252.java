package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009751;
import irvine.oeis.gf.EgfSequence;

/**
 * A024252 Expansion of tan(x)*tan(tanh(x))/2.
 * @author Sean A. Irvine
 */
public class A024252 extends EgfSequence {

  /** Construct the sequence. */
  public A024252() {
    super(0, 2, SQ.multiply(new A009751().s(), Q.HALF));
  }
}
