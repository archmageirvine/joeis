package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013333 sinh(exp(x)-sec(x)) = x + 2/3!*x^3 - 4/4!*x^4 + 12/5!*x^5 - 120/6!*x^6 + ...
 * @author Sean A. Irvine
 */
public class A013333 extends EgfSequence {

  /** Construct the sequence. */
  public A013333() {
    super(0, "sinh((exp(x)-sec(x)))");
  }
}
