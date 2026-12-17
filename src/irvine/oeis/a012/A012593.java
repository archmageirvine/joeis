package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012593 cosh(arcsinh(x)*exp(x))=1+1/2!*x^2+6/3!*x^3+21/4!*x^4+60/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012593 extends EgfSequence {

  /** Construct the sequence. */
  public A012593() {
    super(0, "cosh((asinh(x)*exp(x)))");
  }
}
