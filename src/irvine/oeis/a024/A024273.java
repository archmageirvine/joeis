package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009525;
import irvine.oeis.gf.EgfSequence;

/**
 * A024273 Expansion of sin(tanh(x))*x/2.
 * @author Sean A. Irvine
 */
public class A024273 extends EgfSequence {

  /** Construct the sequence. */
  public A024273() {
    super(0, 2, SQ.multiply(new A009525().s(), Q.HALF));
  }
}
