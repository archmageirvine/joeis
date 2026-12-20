package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009834 Expansion of e.g.f.: tanh(x)*sin(tan(x)) (even part).
 * @author Sean A. Irvine
 */
public class A009834 extends EgfSequence {

  /** Construct the sequence. */
  public A009834() {
    super(0, 2, "tanh(x)*sin(tan(x))");
  }
}
