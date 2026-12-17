package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013310 sin(exp(x)-cos(x))=x+2/2!*x^2-12/4!*x^4-68/5!*x^5-208/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013310 extends EgfSequence {

  /** Construct the sequence. */
  public A013310() {
    super(1, "sin((exp(x)-cos(x)))");
  }
}
