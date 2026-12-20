package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009705;
import irvine.oeis.gf.EgfSequence;

/**
 * A024245 Expansion of tan(tan(x)*sin(x))/2.
 * @author Sean A. Irvine
 */
public class A024245 extends EgfSequence {

  /** Construct the sequence. */
  public A024245() {
    super(0, 2, SQ.multiply(new A009705().s(), Q.HALF));
  }
}
