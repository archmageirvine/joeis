package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009717;
import irvine.oeis.gf.EgfSequence;

/**
 * A024233 Expansion of tan(tanh(x))*sin(x)/2.
 * @author Sean A. Irvine
 */
public class A024233 extends EgfSequence {

  /** Construct the sequence. */
  public A024233() {
    super(0, 2, SQ.multiply(new A009717().s(), Q.HALF));
  }
}
