package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013313 arctan(exp(x)-cos(x))=x+2/2!*x^2-1/3!*x^3-24/4!*x^4-115/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013313 extends EgfSequence {

  /** Construct the sequence. */
  public A013313() {
    super(1, "atan((exp(x)-cos(x)))");
  }
}
