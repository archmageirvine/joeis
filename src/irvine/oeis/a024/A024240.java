package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009609;
import irvine.oeis.gf.EgfSequence;

/**
 * A024240 Expansion of sinh(tan(x)*sin(x))/2.
 * @author Sean A. Irvine
 */
public class A024240 extends EgfSequence {

  /** Construct the sequence. */
  public A024240() {
    super(0, 2, SQ.multiply(new A009609().s(), Q.HALF));
  }
}
