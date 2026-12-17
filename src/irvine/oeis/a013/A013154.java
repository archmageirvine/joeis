package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013154 exp(tanh(x)+arcsinh(x)) = 1+2*x+4/2!*x^2+5/3!*x^3-8/4!*x^4-63/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013154 extends EgfSequence {

  /** Construct the sequence. */
  public A013154() {
    super(0, "exp((tanh(x)+asinh(x)))");
  }
}
