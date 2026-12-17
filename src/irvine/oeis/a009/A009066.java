package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009066 Expansion of e.g.f. cos(tan(sin(x))), even terms only.
 * @author Sean A. Irvine
 */
public class A009066 extends EgfSequence {

  /** Construct the sequence. */
  public A009066() {
    super(0, 2, "cos(tan(sin(x)))");
  }
}
