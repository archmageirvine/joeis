package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009811;
import irvine.oeis.gf.EgfSequence;

/**
 * A024231 Expansion of tanh(tan(x))*sin(x)/2.
 * @author Sean A. Irvine
 */
public class A024231 extends EgfSequence {

  /** Construct the sequence. */
  public A024231() {
    super(0, 2, SQ.multiply(new A009811().s(), Q.HALF));
  }
}
