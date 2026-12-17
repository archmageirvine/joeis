package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012413 sinh(arctan(x)*exp(x)) = x + 2/2!*x^2 + 2/3!*x^3 + 8/4!*x^4 + 80/5!*x^5 +...
 * @author Sean A. Irvine
 */
public class A012413 extends EgfSequence {

  /** Construct the sequence. */
  public A012413() {
    super(0, "sinh((atan(x)*exp(x)))");
  }
}
