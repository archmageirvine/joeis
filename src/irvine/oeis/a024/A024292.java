package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009749;
import irvine.oeis.gf.EgfSequence;

/**
 * A024292 Expansion of tan(x)*tan(sinh(x))/2.
 * @author Sean A. Irvine
 */
public class A024292 extends EgfSequence {

  /** Construct the sequence. */
  public A024292() {
    super(0, 2, SQ.multiply(new A009749().s(), Q.HALF));
  }
}
