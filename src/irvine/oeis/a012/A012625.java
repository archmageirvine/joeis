package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012625 tan(arcsinh(x)*arctan(x))=2/2!*x^2-12/4!*x^4+478/6!*x^6-30072/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012625 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012625() {
    super(0, 2, 2, "tan((asinh(x)*atan(x)))");
  }
}
