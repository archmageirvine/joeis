package irvine.oeis.a047;

import irvine.oeis.gf.GfSequence;

/**
 * A047685 Numerators of coefficients in Taylor series for log(tan(x)/x).
 * @author Sean A. Irvine
 */
public class A047685 extends GfSequence {

  /** Construct the sequence. */
  public A047685() {
    super(0, 2, "log(tan(x)/x)");
  }
}
