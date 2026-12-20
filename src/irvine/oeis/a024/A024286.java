package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009341;
import irvine.oeis.gf.EgfSequence;

/**
 * A024286 Expansion of e.g.f. log(1+sin(x)*x)/2 (even coefficients).
 * @author Sean A. Irvine
 */
public class A024286 extends EgfSequence {

  /** Construct the sequence. */
  public A024286() {
    super(0, 2, SQ.multiply(new A009341().s(), Q.HALF));
  }
}
