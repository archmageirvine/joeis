package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009325;
import irvine.oeis.gf.EgfSequence;

/**
 * A024329 Expansion of log(1+log(1+x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024329 extends EgfSequence {

  /** Construct the sequence. */
  public A024329() {
    super(0, SQ.multiply(new A009325().s(), Q.HALF));
  }
}
