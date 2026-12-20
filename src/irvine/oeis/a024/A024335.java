package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009585;
import irvine.oeis.gf.EgfSequence;

/**
 * A024335 Expansion of sinh(log(1+x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024335 extends EgfSequence {

  /** Construct the sequence. */
  public A024335() {
    super(0, SQ.multiply(new A009585().s(), Q.HALF));
  }
}
