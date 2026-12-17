package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013311 arcsin(exp(x)-cos(x))=x+2/2!*x^2+2/3!*x^3+12/4!*x^4+80/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013311 extends EgfSequence {

  /** Construct the sequence. */
  public A013311() {
    super(1, "asin((exp(x)-cos(x)))");
  }
}
