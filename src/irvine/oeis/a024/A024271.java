package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009748;
import irvine.oeis.gf.EgfSequence;

/**
 * A024271 E.g.f. tan(x)*tan(sin(x))/2, even powers only.
 * @author Sean A. Irvine
 */
public class A024271 extends EgfSequence {

  /** Construct the sequence. */
  public A024271() {
    super(0, 2, SQ.multiply(new A009748().s(), Q.HALF));
  }
}
