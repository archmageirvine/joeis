package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012539 sinh(sinh(x)*arcsin(x))=2/2!*x^2+8/4!*x^4+200/6!*x^6+9088/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012539 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012539() {
    super(0, 2, 2, "sinh((sinh(x)*asin(x)))");
  }
}
