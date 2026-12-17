package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012811 cosh(sec(x)*arctan(x))=1+1/2!*x^2+5/4!*x^4+205/6!*x^6+2473/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012811 extends EgfSequence {

  /** Construct the sequence. */
  public A012811() {
    super(0, 2, "cosh((sec(x)*atan(x)))");
  }
}
