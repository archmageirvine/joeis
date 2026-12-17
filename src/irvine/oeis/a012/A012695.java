package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012695 arctan(tanh(x)*arcsinh(x))=2/2!*x^2-12/4!*x^4-50/6!*x^6+14280/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012695 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012695() {
    super(0, 2, 2, "atan((tanh(x)*asinh(x)))");
  }
}
