package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012561 tanh(sinh(x)*arctan(x))=2/2!*x^2-4/4!*x^4-130/6!*x^6+2200/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012561 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012561() {
    super(0, 2, 2, "tanh((sinh(x)*atan(x)))");
  }
}
