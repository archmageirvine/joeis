package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009667;
import irvine.oeis.gf.EgfSequence;

/**
 * A024225 Expansion of tan(sin(x))*x/2.
 * @author Sean A. Irvine
 */
public class A024225 extends EgfSequence {

  /** Construct the sequence. */
  public A024225() {
    super(0, 2, SQ.multiply(new A009667().s(), Q.HALF));
  }
}
