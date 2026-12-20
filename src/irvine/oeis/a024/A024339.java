package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009645;
import irvine.oeis.gf.EgfSequence;

/**
 * A024339 Expansion of tan(log(1+x))*log(1+x)/2.
 * @author Sean A. Irvine
 */
public class A024339 extends EgfSequence {

  /** Construct the sequence. */
  public A024339() {
    super(0, SQ.multiply(new A009645().s(), Q.HALF));
  }
}
