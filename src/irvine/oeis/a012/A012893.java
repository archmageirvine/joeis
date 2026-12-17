package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012893 arcsinh(sin(x)+log(x+1)) = 2*x-1/2!*x^2-7/3!*x^3+18/4!*x^4+243/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012893 extends EgfSequence {

  /** Construct the sequence. */
  public A012893() {
    super(0, "asinh((sin(x)+log(1+x)))");
  }
}
