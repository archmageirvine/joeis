package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009740;
import irvine.oeis.gf.EgfSequence;

/**
 * A024304 Expansion of tan(x)*sin(sin(x))/2.
 * @author Sean A. Irvine
 */
public class A024304 extends EgfSequence {

  /** Construct the sequence. */
  public A024304() {
    super(0, 2, SQ.multiply(new A009740().s(), Q.HALF));
  }
}
