package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013376 exp(sin(x)-arcsinh(x)) = 1-8/5!*x^5+224/7!*x^7-11024/9!*x^9+8064/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013376 extends EgfSequence {

  /** Construct the sequence. */
  public A013376() {
    super(0, "exp((sin(x)-asinh(x)))");
  }
}
