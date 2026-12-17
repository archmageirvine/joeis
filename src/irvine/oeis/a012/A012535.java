package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012535 arcsin(sinh(x)*arcsin(x))=2/2!*x^2+8/4!*x^4+200/6!*x^6+9088/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012535 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012535() {
    super(0, 2, 2, "asin((sinh(x)*asin(x)))");
  }
}
