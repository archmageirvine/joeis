package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012623 sin(arcsinh(x)*arctan(x))=2/2!*x^2-12/4!*x^4+118/6!*x^6+168/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012623 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012623() {
    super(0, 2, 2, "sin((asinh(x)*atan(x)))");
  }
}
