package irvine.oeis.a002;

import irvine.oeis.gf.GfSequence;

/**
 * A002208 Numerators of coefficients for numerical integration.
 * @author Sean A. Irvine
 */
public class A002208 extends GfSequence {

  /** Construct the sequence. */
  public A002208() {
    super(0, "1/((1-x)*(-log(1-x)/x))");
  }
}
