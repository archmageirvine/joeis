package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009834;
import irvine.oeis.gf.EgfSequence;

/**
 * A024229 Expansion of e.g.f.: tanh(x)*sin(tan(x))/2 (even part).
 * @author Sean A. Irvine
 */
public class A024229 extends EgfSequence {

  /** Construct the sequence. */
  public A024229() {
    super(0, 2, SQ.multiply(new A009834().s(), Q.HALF));
  }
}
