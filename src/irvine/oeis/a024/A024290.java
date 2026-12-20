package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009710;
import irvine.oeis.gf.EgfSequence;

/**
 * A024290 Expansion of tan(tan(x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024290 extends EgfSequence {

  /** Construct the sequence. */
  public A024290() {
    super(0, 2, SQ.multiply(new A009710().s(), Q.HALF));
  }
}
