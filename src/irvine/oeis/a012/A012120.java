package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012120 cosh(arcsin(arcsinh(x)))=1+1/2!*x^2+1/4!*x^4+49/6!*x^6+1/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012120 extends EgfSequence {

  /** Construct the sequence. */
  public A012120() {
    super(0, 2, "cosh(asin(asinh(x)))");
  }
}
