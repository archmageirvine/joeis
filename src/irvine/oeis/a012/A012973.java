package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012973 exp(arctan(x)+sin(x))=1+2*x+4/2!*x^2+5/3!*x^3-8/4!*x^4-63/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012973 extends EgfSequence {

  /** Construct the sequence. */
  public A012973() {
    super(0, "exp((atan(x)+sin(x)))");
  }
}
