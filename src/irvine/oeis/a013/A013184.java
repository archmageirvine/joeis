package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013184 exp(arctanh(x)+tanh(x)) = 1+2*x+4/2!*x^2+8/3!*x^3+16/4!*x^4+72/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013184 extends EgfSequence {

  /** Construct the sequence. */
  public A013184() {
    super(0, "exp((atanh(x)+tanh(x)))");
  }
}
