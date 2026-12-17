package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013182 exp(arctanh(x)+sinh(x))=1+2*x+4/2!*x^2+11/3!*x^3+40/4!*x^4+177/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013182 extends EgfSequence {

  /** Construct the sequence. */
  public A013182() {
    super(0, "exp((atanh(x)+sinh(x)))");
  }
}
