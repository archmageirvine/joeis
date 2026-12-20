package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009595;
import irvine.oeis.gf.EgfSequence;

/**
 * A024238 Expansion of sinh(sin(x)*x)/2.
 * @author Sean A. Irvine
 */
public class A024238 extends EgfSequence {

  /** Construct the sequence. */
  public A024238() {
    super(0, 2, SQ.multiply(new A009595().s(), Q.HALF));
  }
}
