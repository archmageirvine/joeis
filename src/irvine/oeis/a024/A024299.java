package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009403;
import irvine.oeis.gf.EgfSequence;

/**
 * A024299 a(n) = (2*n)! [x^(2*n)] log(1 + tanh(x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024299 extends EgfSequence {

  /** Construct the sequence. */
  public A024299() {
    super(0, 2, SQ.multiply(new A009403().s(), Q.HALF));
  }
}
