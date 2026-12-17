package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009067 Expansion of e.g.f. cos(tan(sinh(x))), even terms only.
 * @author Sean A. Irvine
 */
public class A009067 extends EgfSequence {

  /** Construct the sequence. */
  public A009067() {
    super(0, 2, "cos(tan(sinh(x)))");
  }
}
