package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013065 cosh(sinh(x)+arctan(x))=1+4/2!*x^2+8/4!*x^4+214/6!*x^6-2120/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013065 extends EgfSequence {

  /** Construct the sequence. */
  public A013065() {
    super(0, 2, "cosh((sinh(x)+atan(x)))");
  }
}
