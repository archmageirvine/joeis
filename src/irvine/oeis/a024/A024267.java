package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009514;
import irvine.oeis.gf.EgfSequence;

/**
 * A024267 Expansion of sin(tan(x)*sinh(x))/2.
 * @author Sean A. Irvine
 */
public class A024267 extends EgfSequence {

  /** Construct the sequence. */
  public A024267() {
    super(0, 2, SQ.multiply(new A009514().s(), Q.HALF));
  }
}
