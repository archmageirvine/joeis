package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012435 arctan(arctan(x)*arcsin(x))=2/2!*x^2-4/4!*x^4-82/6!*x^6+3096/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012435 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012435() {
    super(0, 2, 2, "atan((atan(x)*asin(x)))");
  }
}
