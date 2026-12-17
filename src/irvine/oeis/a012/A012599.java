package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012599 sin(arcsinh(x)*arcsin(x))=2/2!*x^2-32/6!*x^6-4608/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012599 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012599() {
    super(0, 2, 4, "sin((asinh(x)*asin(x)))");
  }
}
