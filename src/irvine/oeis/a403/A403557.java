package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403557 Expansion of (6 - 4*x^2 - 3*x^3)/((1 + x)*(1 - x - x^3 + x^4 - x^5)).
 * @author Sean A. Irvine
 */
public class A403557 extends GfSequence {

  /** Construct the sequence. */
  public A403557() {
    super(0, "(6 - 4*x^2 - 3*x^3)/((1 + x)*(1 - x - x^3 + x^4 - x^5))");
  }
}
