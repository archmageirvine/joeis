package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012694 exp(tanh(x)*arcsinh(x))=1+2/2!*x^2-50/6!*x^6+1400/8!*x^8-35222/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012694 extends EgfSequence {

  /** Construct the sequence. */
  public A012694() {
    super(0, 2, "exp((tanh(x)*asinh(x)))");
  }
}
