package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012096 cosh(arcsin(arctan(x)))=1+1/2!*x^2-3/4!*x^4+69/6!*x^6-2503/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012096 extends EgfSequence {

  /** Construct the sequence. */
  public A012096() {
    super(0, 2, "cosh(asin(atan(x)))");
  }
}
