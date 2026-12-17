package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012192 cosh(arctan(sin(x)))=1+1/2!*x^2-11/4!*x^4+301/6!*x^6-16631/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012192 extends EgfSequence {

  /** Construct the sequence. */
  public A012192() {
    super(0, 2, "cosh(atan(sin(x)))");
  }
}
