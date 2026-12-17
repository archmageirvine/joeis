package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013314 cos(exp(x)-cos(x))=1-1/2!*x^2-6/3!*x^3-15/4!*x^4+183/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013314 extends EgfSequence {

  /** Construct the sequence. */
  public A013314() {
    super(0, "cos((exp(x)-cos(x)))");
  }
}
