package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012679 tan(tanh(x)*arctan(x))=2/2!*x^2-16/4!*x^4+560/6!*x^6-39296/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012679 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012679() {
    super(0, 2, 2, "tan((tanh(x)*atan(x)))");
  }
}
