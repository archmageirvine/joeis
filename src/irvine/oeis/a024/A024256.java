package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009360;
import irvine.oeis.gf.EgfSequence;

/**
 * A024256 Expansion of log(1+sinh(x)*x)/2.
 * @author Sean A. Irvine
 */
public class A024256 extends EgfSequence {

  /** Construct the sequence. */
  public A024256() {
    super(0, 2, SQ.multiply(new A009360().s(), Q.HALF));
  }
}
