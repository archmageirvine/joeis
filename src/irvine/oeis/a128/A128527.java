package irvine.oeis.a128;

import irvine.oeis.gf.GfSequence;

/**
 * A128527 Number of 5-indecomposable (connected) graphs on n nodes.
 * @author Sean A. Irvine
 */
public class A128527 extends GfSequence {

  /** Construct the sequence. */
  public A128527() {
    super(0, "x/((1-x)*(1-x^2)^2*(1-x^3)^8*(1-x^4)^44) + 1 - x^3 - 5*x^4 - 37*x^5 + 38*x^6 + 651*x^7 + 10539*x^8 + 259303*x^9 + 548*x^10 + 416*x^11 + 286*x^12");
  }
}
