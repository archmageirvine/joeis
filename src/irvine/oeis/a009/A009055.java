package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009055 Expansion of e.g.f. cos(sinh(tan(x))), even terms only.
 * @author Sean A. Irvine
 */
public class A009055 extends EgfSequence {

  /** Construct the sequence. */
  public A009055() {
    super(0, 2, "cos(sinh(tan(x)))");
  }
}
