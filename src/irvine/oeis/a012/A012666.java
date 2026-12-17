package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012666 sinh(tanh(x)*arcsin(x))=2/2!*x^2-4/4!*x^4+230/6!*x^6-3848/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012666 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012666() {
    super(0, 2, 2, "sinh((tanh(x)*asin(x)))");
  }
}
