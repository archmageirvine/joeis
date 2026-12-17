package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012439 tanh(arctan(x)*arcsin(x))=2/2!*x^2-4/4!*x^4-82/6!*x^6+3096/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012439 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012439() {
    super(0, 2, 2, "tanh((atan(x)*asin(x)))");
  }
}
