package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009746;
import irvine.oeis.gf.EgfSequence;

/**
 * A024291 Expansion of tan(x)*sinh(tan(x))/2.
 * @author Sean A. Irvine
 */
public class A024291 extends EgfSequence {

  /** Construct the sequence. */
  public A024291() {
    super(0, 2, SQ.multiply(new A009746().s(), Q.HALF));
  }
}
