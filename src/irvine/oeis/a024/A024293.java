package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009344;
import irvine.oeis.gf.EgfSequence;

/**
 * A024293 Expansion of e.g.f. log(1 + sin(x)^2)/2 (even-indexed coefficients).
 * @author Sean A. Irvine
 */
public class A024293 extends EgfSequence {

  /** Construct the sequence. */
  public A024293() {
    super(0, 2, SQ.multiply(new A009344().s(), Q.HALF));
  }
}
