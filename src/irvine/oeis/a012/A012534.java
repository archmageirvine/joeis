package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012534 sin(sinh(x)*arcsin(x))=2/2!*x^2+8/4!*x^4-40/6!*x^6-4352/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012534 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012534() {
    super(0, 2, 2, "sin((sinh(x)*asin(x)))");
  }
}
