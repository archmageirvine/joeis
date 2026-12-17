package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012729 arcsin(arctanh(x)*arctan(x))=2/2!*x^2+328/6!*x^6+1402272/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012729 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012729() {
    super(0, 2, 4, "asin((atanh(x)*atan(x)))");
  }
}
