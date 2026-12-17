package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012585 sin(arcsinh(x)*exp(x)) = x+2/2!*x^2+1/3!*x^3-12/4!*x^4-75/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012585 extends EgfSequence {

  /** Construct the sequence. */
  public A012585() {
    super(1, "sin((asinh(x)*exp(x)))");
  }
}
