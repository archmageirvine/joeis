package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012693 arctan(tanh(x)*sinh(x))=2/2!*x^2-4/4!*x^4-178/6!*x^6+5336/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012693 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012693() {
    super(0, 2, 2, "atan((tanh(x)*sinh(x)))");
  }
}
