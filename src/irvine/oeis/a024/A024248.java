package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009515;
import irvine.oeis.gf.EgfSequence;

/**
 * A024248 Expansion of sin(tan(x)*x)/2.
 * @author Sean A. Irvine
 */
public class A024248 extends EgfSequence {

  /** Construct the sequence. */
  public A024248() {
    super(0, 2, SQ.multiply(new A009515().s(), Q.HALF));
  }
}
