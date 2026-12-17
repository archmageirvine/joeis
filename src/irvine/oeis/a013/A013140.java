package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013140 exp(tanh(x)+arctan(x))=1+2*x+4/2!*x^2+4/3!*x^3-16/4!*x^4-88/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013140 extends EgfSequence {

  /** Construct the sequence. */
  public A013140() {
    super(0, "exp((tanh(x)+atan(x)))");
  }
}
