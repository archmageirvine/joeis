package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012554 exp(sinh(x)*arctan(x))=1+2/2!*x^2+8/4!*x^4+110/6!*x^6+520/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012554 extends EgfSequence {

  /** Construct the sequence. */
  public A012554() {
    super(0, 2, "exp((sinh(x)*atan(x)))");
  }
}
