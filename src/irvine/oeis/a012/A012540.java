package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012540 tanh(sinh(x)*arcsin(x))=2/2!*x^2+8/4!*x^4-160/6!*x^6-11072/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012540 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012540() {
    super(0, 2, 2, "tanh((sinh(x)*asin(x)))");
  }
}
