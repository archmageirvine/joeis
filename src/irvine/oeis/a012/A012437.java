package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012437 sinh(arctan(x)*arcsin(x))=2/2!*x^2-4/4!*x^4+278/6!*x^6-6984/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012437 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012437() {
    super(0, 2, 2, "sinh((atan(x)*asin(x)))");
  }
}
