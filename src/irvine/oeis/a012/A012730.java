package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012730 tan(arctanh(x)*arctan(x))=2/2!*x^2+448/6!*x^6+2138112/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012730 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012730() {
    super(0, 2, 4, "tan((atanh(x)*atan(x)))");
  }
}
