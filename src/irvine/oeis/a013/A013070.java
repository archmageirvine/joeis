package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013070 sin(arcsinh(x)+log(x+1)) = 2*x-1/2!*x^2-7/3!*x^3+18/4!*x^4-5/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013070 extends EgfSequence {

  /** Construct the sequence. */
  public A013070() {
    super(0, "sin((asinh(x)+log(1+x)))");
  }
}
