package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013312 tan(exp(x)-cos(x)) = x + 2/2!*x^2 + 3/3!*x^3 + 24/4!*x^4 + 157/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013312 extends EgfSequence {

  /** Construct the sequence. */
  public A013312() {
    super(0, "tan((exp(x)-cos(x)))");
  }
}
