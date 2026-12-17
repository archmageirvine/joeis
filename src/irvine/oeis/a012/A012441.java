package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012441 cosh(arctan(x)*arcsin(x))=1+12/4!*x^4-120/6!*x^6+11088/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012441 extends EgfSequence {

  /** Construct the sequence. */
  public A012441() {
    super(0, 2, "cosh((atan(x)*asin(x)))");
  }
}
