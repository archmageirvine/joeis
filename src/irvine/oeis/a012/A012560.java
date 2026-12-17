package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012560 sinh(sinh(x)*arctan(x))=2/2!*x^2-4/4!*x^4+230/6!*x^6-7880/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012560 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012560() {
    super(0, 2, 2, "sinh((sinh(x)*atan(x)))");
  }
}
