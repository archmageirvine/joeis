package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012563 cosh(sinh(x)*arctan(x))=1+12/4!*x^4-120/6!*x^6+8400/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012563 extends EgfSequence {

  /** Construct the sequence. */
  public A012563() {
    super(0, 2, "cosh((sinh(x)*atan(x)))");
  }
}
