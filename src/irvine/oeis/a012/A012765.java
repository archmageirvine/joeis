package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012765 exp(cosh(x)*arcsin(x))=1+x+1/2!*x^2+5/3!*x^3+17/4!*x^4+65/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012765 extends EgfSequence {

  /** Construct the sequence. */
  public A012765() {
    super(0, "exp((cosh(x)*asin(x)))");
  }
}
