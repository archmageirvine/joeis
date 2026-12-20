package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009359;
import irvine.oeis.gf.EgfSequence;

/**
 * A024275 E.g.f: log(1+sinh(x)*sin(x))/2 (even powers only).
 * @author Sean A. Irvine
 */
public class A024275 extends EgfSequence {

  /** Construct the sequence. */
  public A024275() {
    super(0, 2, SQ.multiply(new A009359().s(), Q.HALF));
  }
}
