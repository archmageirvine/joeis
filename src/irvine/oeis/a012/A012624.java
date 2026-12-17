package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012624 arcsin(arcsinh(x)*arctan(x))=2/2!*x^2-12/4!*x^4+358/6!*x^6-19992/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012624 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012624() {
    super(0, 2, 2, "asin((asinh(x)*atan(x)))");
  }
}
