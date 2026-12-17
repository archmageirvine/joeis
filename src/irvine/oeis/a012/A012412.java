package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012412 cos(arctan(x)*exp(x))=1-1/2!*x^2-6/3!*x^3-15/4!*x^4+20/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012412 extends EgfSequence {

  /** Construct the sequence. */
  public A012412() {
    super(0, "cos((atan(x)*exp(x)))");
  }
}
