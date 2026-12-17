package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012411 arctan(arctan(x)*exp(x)) = x + 2/2!*x^2 - 1/3!*x^3 - 28/4!*x^4 - 107/5!*x^5 + ...
 * @author Sean A. Irvine
 */
public class A012411 extends EgfSequence {

  /** Construct the sequence. */
  public A012411() {
    super(0, "atan((atan(x)*exp(x)))");
  }
}
