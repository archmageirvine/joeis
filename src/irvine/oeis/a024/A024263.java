package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009611;
import irvine.oeis.gf.EgfSequence;

/**
 * A024263 Expansion of sinh(tan(x)*x)/2.
 * @author Sean A. Irvine
 */
public class A024263 extends EgfSequence {

  /** Construct the sequence. */
  public A024263() {
    super(0, 2, SQ.multiply(new A009611().s(), Q.HALF));
  }
}
