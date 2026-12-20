package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009698;
import irvine.oeis.gf.EgfSequence;

/**
 * A024278 Expansion of e.g.f.: tan(tan(x))*sin(x)/2.
 * @author Sean A. Irvine
 */
public class A024278 extends EgfSequence {

  /** Construct the sequence. */
  public A024278() {
    super(0, 2, SQ.multiply(new A009698().s(), Q.HALF));
  }
}
