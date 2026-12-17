package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012557 tan(sinh(x)*arctan(x))=2/2!*x^2-4/4!*x^4+350/6!*x^6-11240/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012557 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012557() {
    super(0, 2, 2, "tan((sinh(x)*atan(x)))");
  }
}
