package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012213 exp(arctan(arcsinh(x)))=1+x+1/2!*x^2-2/3!*x^3-11/4!*x^4+24/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012213 extends EgfSequence {

  /** Construct the sequence. */
  public A012213() {
    super(0, "exp(atan(asinh(x)))");
  }
}
