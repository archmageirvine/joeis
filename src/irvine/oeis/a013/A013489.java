package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013489 exp(sinh(x)-arcsinh(x))=1+2/3!*x^3-8/5!*x^5+40/6!*x^6+226/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013489 extends EgfSequence {

  /** Construct the sequence. */
  public A013489() {
    super(0, "exp((sinh(x)-asinh(x)))");
  }
}
