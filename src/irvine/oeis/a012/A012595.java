package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012595 sech(arcsinh(x)*exp(x))=1-1/2!*x^2-6/3!*x^3-15/4!*x^4+60/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012595 extends EgfSequence {

  /** Construct the sequence. */
  public A012595() {
    super(0, "sech((asinh(x)*exp(x)))");
  }
}
