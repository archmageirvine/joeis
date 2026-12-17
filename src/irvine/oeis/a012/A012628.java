package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012628 arcsinh(arcsinh(x)*arctan(x))=2/2!*x^2-12/4!*x^4+118/6!*x^6+168/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012628 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012628() {
    super(0, 2, 2, "asinh((asinh(x)*atan(x)))");
  }
}
