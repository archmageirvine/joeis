package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012602 arctan(arcsinh(x)*arcsin(x))=2/2!*x^2-152/6!*x^6+469152/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012602 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012602() {
    super(0, 2, 4, "atan((asinh(x)*asin(x)))");
  }
}
