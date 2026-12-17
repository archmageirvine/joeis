package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012343 arctan(arcsin(x)*arcsin(x))=2/2!*x^2+8/4!*x^4-112/6!*x^6-8832/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012343 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012343() {
    super(0, 2, 2, "atan((asin(x)^2))");
  }
}
