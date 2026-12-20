package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009508;
import irvine.oeis.gf.EgfSequence;

/**
 * A024226 Expansion of sin(tan(x))*x/2.
 * @author Sean A. Irvine
 */
public class A024226 extends EgfSequence {

  /** Construct the sequence. */
  public A024226() {
    super(0, 2, SQ.multiply(new A009508().s(), Q.HALF));
  }
}
