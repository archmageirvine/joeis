package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012422 arcsin(arctan(x)*sin(x))=2/2!*x^2-12/4!*x^4+310/6!*x^6-17304/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012422 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012422() {
    super(0, 2, 2, "asin((atan(x)*sin(x)))");
  }
}
