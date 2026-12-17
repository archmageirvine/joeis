package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013056 exp(sinh(x)+arctan(x))=1+2*x+4/2!*x^2+7/3!*x^3+8/4!*x^4+17/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013056 extends EgfSequence {

  /** Construct the sequence. */
  public A013056() {
    super(0, "exp((sinh(x)+atan(x)))");
  }
}
