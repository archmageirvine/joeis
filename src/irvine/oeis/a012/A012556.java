package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012556 arcsin(sinh(x)*arctan(x))=2/2!*x^2-4/4!*x^4+230/6!*x^6-7880/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012556 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012556() {
    super(0, 2, 2, "asin((sinh(x)*atan(x)))");
  }
}
