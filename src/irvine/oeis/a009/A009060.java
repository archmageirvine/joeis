package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009060 Expansion of e.g.f. cos(sinh(x)*cos(x)), even terms only.
 * @author Sean A. Irvine
 */
public class A009060 extends EgfSequence {

  /** Construct the sequence. */
  public A009060() {
    super(0, 2, "cos((sinh(x)*cos(x)))");
  }
}
