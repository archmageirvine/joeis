package irvine.oeis.a128;

import irvine.oeis.gf.GfSequence;

/**
 * A128528 Number of 6-indecomposable (connected) graphs on n nodes.
 * @author Sean A. Irvine
 */
public class A128528 extends GfSequence {

  /** Construct the sequence. */
  public A128528() {
    super(0, "x/((1-x)*(1-x^2)^2*(1-x^3)^8*(1-x^4)^44*(1-x^5)^333) + 1 - x^3 - 5*x^4 - 37*x^5 - 295*x^6 + 318*x^7 + 9540*x^8 + 255640*x^9 + 11694624*x^10 + 1006613825*x^11 + 25539*x^12 + 25593*x^13 + 30877*x^14 + 34220*x^15");
  }
}
