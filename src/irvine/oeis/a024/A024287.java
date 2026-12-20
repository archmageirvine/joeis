package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009613;
import irvine.oeis.gf.EgfSequence;

/**
 * A024287 Expansion of sinh(tan(x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024287 extends EgfSequence {

  /** Construct the sequence. */
  public A024287() {
    super(0, 2, SQ.multiply(new A009613().s(), Q.HALF));
  }
}
