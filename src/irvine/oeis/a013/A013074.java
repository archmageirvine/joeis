package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013074 cos(arcsinh(x)+log(x+1)) = 1-4/2!*x^2+6/3!*x^3+5/4!*x^4-10/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013074 extends EgfSequence {

  /** Construct the sequence. */
  public A013074() {
    super(0, "cos((asinh(x)+log(1+x)))");
  }
}
