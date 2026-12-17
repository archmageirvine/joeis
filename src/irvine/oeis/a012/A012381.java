package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012381 arcsinh(tan(x)*arcsin(x))=2/2!*x^2+12/4!*x^4+70/6!*x^6-4200/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012381 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012381() {
    super(0, 2, 2, "asinh((tan(x)*asin(x)))");
  }
}
