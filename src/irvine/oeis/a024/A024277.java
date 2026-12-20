package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009398;
import irvine.oeis.gf.EgfSequence;

/**
 * A024277 E.g.f.: log(1+tanh(x)*tan(x))/2 (even powers only).
 * @author Sean A. Irvine
 */
public class A024277 extends EgfSequence {

  /** Construct the sequence. */
  public A024277() {
    super(0, 2, SQ.multiply(new A009398().s(), Q.HALF));
  }
}
