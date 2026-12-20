package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009575;
import irvine.oeis.gf.EgfSequence;

/**
 * A024337 Expansion of sinh(log(1+x))*log(1+x)/2.
 * @author Sean A. Irvine
 */
public class A024337 extends EgfSequence {

  /** Construct the sequence. */
  public A024337() {
    super(0, SQ.multiply(new A009575().s(), Q.HALF));
  }
}
