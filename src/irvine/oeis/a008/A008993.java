package irvine.oeis.a008;

import irvine.oeis.gf.GfSequence;

/**
 * A008993 Numerators of coefficients in expansion of cube root of sin(x).
 * @author Sean A. Irvine
 */
public class A008993 extends GfSequence {

  /** Construct the sequence. */
  public A008993() {
    super(0, 2, "exp(log(sin(x)/x)/3)");
  }
}
