package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012724 sinh(arctanh(x)*arcsin(x))=2/2!*x^2+12/4!*x^4+358/6!*x^6+19992/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012724 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012724() {
    super(0, 2, 2, "sinh((atanh(x)*asin(x)))");
  }
}
