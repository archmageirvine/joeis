package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009113 Expansion of e.g.f. cos(x)/exp(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009113 extends EgfSequence {

  /** Construct the sequence. */
  public A009113() {
    super(0, "cos(x)/exp(sinh(x))");
  }
}
