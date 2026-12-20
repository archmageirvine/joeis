package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009610;
import irvine.oeis.gf.EgfSequence;

/**
 * A024276 Expansion of sinh(tan(x)*sinh(x))/2.
 * @author Sean A. Irvine
 */
public class A024276 extends EgfSequence {

  /** Construct the sequence. */
  public A024276() {
    super(0, 2, SQ.multiply(new A009610().s(), Q.HALF));
  }
}
