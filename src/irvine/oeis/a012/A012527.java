package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012527 arctan(sinh(x)*sin(x))=2/2!*x^2-248/6!*x^6+766112/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012527 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012527() {
    super(0, 2, 4, "atan((sinh(x)*sin(x)))");
  }
}
