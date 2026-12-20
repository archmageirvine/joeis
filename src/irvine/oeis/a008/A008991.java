package irvine.oeis.a008;

import irvine.oeis.gf.GfSequence;

/**
 * A008991 Numerators of coefficients in expansion of sqrt(sin(x)/x) (even powers only).
 * @author Sean A. Irvine
 */
public class A008991 extends GfSequence {

  /** Construct the sequence. */
  public A008991() {
    super(0, 2, "sqrt(sin(x)/x)");
  }
}
