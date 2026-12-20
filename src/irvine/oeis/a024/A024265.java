package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009707;
import irvine.oeis.gf.EgfSequence;

/**
 * A024265 Expansion of tan(tan(x) * x)/2.
 * @author Sean A. Irvine
 */
public class A024265 extends EgfSequence {

  /** Construct the sequence. */
  public A024265() {
    super(0, 2, SQ.multiply(new A009707().s(), Q.HALF));
  }
}
