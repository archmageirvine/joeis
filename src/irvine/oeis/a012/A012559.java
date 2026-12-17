package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012559 cos(sinh(x)*arctan(x))=1-12/4!*x^4+120/6!*x^6-5040/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012559 extends EgfSequence {

  /** Construct the sequence. */
  public A012559() {
    super(0, 2, "cos((sinh(x)*atan(x)))");
  }
}
