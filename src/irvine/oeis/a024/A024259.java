package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009606;
import irvine.oeis.gf.EgfSequence;

/**
 * A024259 Expansion of sinh(tan(x))*sin(x)/2.
 * @author Sean A. Irvine
 */
public class A024259 extends EgfSequence {

  /** Construct the sequence. */
  public A024259() {
    super(0, 2, SQ.multiply(new A009606().s(), Q.HALF));
  }
}
