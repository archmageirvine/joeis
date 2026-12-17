package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012427 tanh(arctan(x)*sin(x))=2/2!*x^2-12/4!*x^4-50/6!*x^6+12936/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012427 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012427() {
    super(0, 2, 2, "tanh((atan(x)*sin(x)))");
  }
}
