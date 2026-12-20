package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009591;
import irvine.oeis.gf.EgfSequence;

/**
 * A024232 Expansion of sinh(sin(x))*sin(x)/2.
 * @author Sean A. Irvine
 */
public class A024232 extends EgfSequence {

  /** Construct the sequence. */
  public A024232() {
    super(0, 2, SQ.multiply(new A009591().s(), Q.HALF));
  }
}
