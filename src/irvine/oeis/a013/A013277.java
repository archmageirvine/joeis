package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013277 tanh(log(x+1)-arcsinh(x))=-1/2!*x^2+3/3!*x^3-6/4!*x^4+15/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013277 extends EgfSequence {

  /** Construct the sequence. */
  public A013277() {
    super(0, "tanh((log(1+x)-asinh(x)))");
  }
}
