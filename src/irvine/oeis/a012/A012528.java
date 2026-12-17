package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012528 sinh(sinh(x)*sin(x))=2/2!*x^2+112/6!*x^6+10112/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012528 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012528() {
    super(0, 2, 4, "sinh((sinh(x)*sin(x)))");
  }
}
