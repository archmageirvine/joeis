package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013413 cosh(arcsin(x)-arctan(x))=1+90/6!*x^6-2520/8!*x^8+368550/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013413 extends EgfSequence {

  /** Construct the sequence. */
  public A013413() {
    super(0, 2, "cosh((asin(x)-atan(x)))");
  }
}
