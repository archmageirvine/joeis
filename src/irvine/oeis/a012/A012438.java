package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012438 arcsinh(arctan(x)*arcsin(x))=2/2!*x^2-4/4!*x^4+38/6!*x^6-264/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012438 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012438() {
    super(0, 2, 2, "asinh((atan(x)*asin(x)))");
  }
}
