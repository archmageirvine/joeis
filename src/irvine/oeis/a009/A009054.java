package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009054 Expansion of e.g.f. cos(sinh(sin(x))), even terms only.
 * @author Sean A. Irvine
 */
public class A009054 extends EgfSequence {

  /** Construct the sequence. */
  public A009054() {
    super(0, 2, "cos(sinh(sin(x)))");
  }
}
