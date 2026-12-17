package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012417 cosh(arctan(x)*exp(x))=1+1/2!*x^2+6/3!*x^3+17/4!*x^4+20/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012417 extends EgfSequence {

  /** Construct the sequence. */
  public A012417() {
    super(0, "cosh((atan(x)*exp(x)))");
  }
}
