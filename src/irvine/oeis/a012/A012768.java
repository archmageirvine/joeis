package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012768 exp(cosh(x)*arctan(x))=1+x+1/2!*x^2+2/3!*x^3+5/4!*x^4+20/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012768 extends EgfSequence {

  /** Construct the sequence. */
  public A012768() {
    super(0, "exp((cosh(x)*atan(x)))");
  }
}
