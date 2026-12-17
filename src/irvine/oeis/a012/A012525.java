package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012525 arcsin(sinh(x)*sin(x)) = 2/2!*x^2+112/6!*x^6+252032/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012525 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012525() {
    super(0, 2, 4, "asin((sinh(x)*sin(x)))");
  }
}
