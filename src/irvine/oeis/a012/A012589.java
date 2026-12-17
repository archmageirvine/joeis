package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012589 cos(arcsinh(x)*exp(x))=1-1/2!*x^2-6/3!*x^3-19/4!*x^4-20/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012589 extends EgfSequence {

  /** Construct the sequence. */
  public A012589() {
    super(0, "cos((asinh(x)*exp(x)))");
  }
}
