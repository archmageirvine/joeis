package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012034 exp(sin(arcsinh(x))) = 1+x+1/2!*x^2-1/3!*x^3-7/4!*x^4+1/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012034 extends EgfSequence {

  /** Construct the sequence. */
  public A012034() {
    super(0, "exp(sin(asinh(x)))");
  }
}
