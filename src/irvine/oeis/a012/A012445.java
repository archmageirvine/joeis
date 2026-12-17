package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012445 sin(arctan(x)*tan(x))=2/2!*x^2+40/6!*x^6-2688/8!*x^8-31712/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012445 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012445() {
    super(0, 2, 2, "sin((atan(x)*tan(x)))");
  }
}
