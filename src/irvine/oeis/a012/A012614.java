package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012614 arctan(arcsinh(x)*tan(x))=2/2!*x^2+4/4!*x^4-130/6!*x^6-6232/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012614 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012614() {
    super(0, 2, 2, "atan((asinh(x)*tan(x)))");
  }
}
