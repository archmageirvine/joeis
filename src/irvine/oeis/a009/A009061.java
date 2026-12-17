package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009061 Expansion of e.g.f. cos(sinh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009061 extends EgfSequence {

  /** Construct the sequence. */
  public A009061() {
    super(0, "cos(sinh(x)*exp(x))");
  }
}
