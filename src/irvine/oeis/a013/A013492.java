package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013492 exp(arcsinh(x)-log(x+1)) = 1+1/2!*x^2-3/3!*x^3+9/4!*x^4-45/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013492 extends EgfSequence {

  /** Construct the sequence. */
  public A013492() {
    super(0, "exp((asinh(x)-log(1+x)))");
  }
}
