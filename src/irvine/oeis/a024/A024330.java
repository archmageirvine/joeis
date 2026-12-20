package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009779;
import irvine.oeis.gf.EgfSequence;

/**
 * A024330 Expansion of tanh(log(1+x))*log(1+x)/2.
 * @author Sean A. Irvine
 */
public class A024330 extends EgfSequence {

  /** Construct the sequence. */
  public A024330() {
    super(0, SQ.multiply(new A009779().s(), Q.HALF));
  }
}
