package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013174 exp(arctanh(x) + arctan(x)) = 1 + 2*x + 4/2!*x^2 + 8/3!*x^3 + 16/4!*x^4 + 80/5!*x^5 +...
 * @author Sean A. Irvine
 */
public class A013174 extends EgfSequence {

  /** Construct the sequence. */
  public A013174() {
    super(0, "exp((atanh(x)+atan(x)))");
  }
}
