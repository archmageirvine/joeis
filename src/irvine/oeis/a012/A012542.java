package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012542 cosh(sinh(x)*arcsin(x))=1+12/4!*x^4+240/6!*x^6+8400/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012542 extends EgfSequence {

  /** Construct the sequence. */
  public A012542() {
    super(0, 2, "cosh((sinh(x)*asin(x)))");
  }
}
