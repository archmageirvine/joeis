package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012588 Expansion of e.g.f. arctan(arcsinh(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012588 extends EgfSequence {

  /** Construct the sequence. */
  public A012588() {
    super(0, "atan((asinh(x)*exp(x)))");
  }
}
