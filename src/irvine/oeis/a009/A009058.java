package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009058 Expansion of e.g.f. cos(sinh(x))/cos(x), even terms only.
 * @author Sean A. Irvine
 */
public class A009058 extends EgfSequence {

  /** Construct the sequence. */
  public A009058() {
    super(0, 2, "cos(sinh(x))/cos(x)");
  }
}
