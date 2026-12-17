package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009074 Expansion of e.g.f. cos(tan(x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009074 extends EgfSequence {

  /** Construct the sequence. */
  public A009074() {
    super(0, "cos(tan(x))/exp(x)");
  }
}
