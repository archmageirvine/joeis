package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013412 arcsinh(arcsin(x)-arctan(x))=3/3!*x^3-15/5!*x^5+945/7!*x^7-36855/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013412 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013412() {
    super(0, 3, 2, "asinh((asin(x)-atan(x)))");
  }
}
