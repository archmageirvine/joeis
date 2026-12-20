package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009493;
import irvine.oeis.gf.EgfSequence;

/**
 * A024302 Expansion of sin(sinh(x))*x/2.
 * @author Sean A. Irvine
 */
public class A024302 extends EgfSequence {

  /** Construct the sequence. */
  public A024302() {
    super(0, 2, SQ.multiply(new A009493().s(), Q.HALF));
  }
}
