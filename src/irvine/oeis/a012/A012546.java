package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012546 arcsin(sinh(x)*tan(x))=2/2!*x^2+12/4!*x^4+262/6!*x^6+13272/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012546 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012546() {
    super(0, 2, 2, "asin((sinh(x)*tan(x)))");
  }
}
