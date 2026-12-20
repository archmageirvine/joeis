package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009546;
import irvine.oeis.gf.EgfSequence;

/**
 * A024270 Expansion of sin(x)*sin(sin(x))/2.
 * @author Sean A. Irvine
 */
public class A024270 extends EgfSequence {

  /** Construct the sequence. */
  public A024270() {
    super(0, 2, SQ.multiply(new A009546().s(), Q.HALF));
  }
}
