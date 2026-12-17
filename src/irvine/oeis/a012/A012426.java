package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012426 arcsinh(arctan(x)*sin(x))=2/2!*x^2-12/4!*x^4+70/6!*x^6+2856/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012426 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012426() {
    super(0, 2, 2, "asinh((atan(x)*sin(x)))");
  }
}
