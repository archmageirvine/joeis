package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009815;
import irvine.oeis.gf.EgfSequence;

/**
 * A024239 Expansion of tanh(tan(x)*sin(x))/2.
 * @author Sean A. Irvine
 */
public class A024239 extends EgfSequence {

  /** Construct the sequence. */
  public A024239() {
    super(0, 2, SQ.multiply(new A009815().s(), Q.HALF));
  }
}
