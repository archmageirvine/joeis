package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012555 sin(sinh(x)*arctan(x))=2/2!*x^2-4/4!*x^4-10/6!*x^6-1160/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012555 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012555() {
    super(0, 2, 2, "sin((sinh(x)*atan(x)))");
  }
}
