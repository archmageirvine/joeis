package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013320 sec(exp(x)-cos(x))=1+1/2!*x^2+6/3!*x^3+21/4!*x^4+120/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013320 extends EgfSequence {

  /** Construct the sequence. */
  public A013320() {
    super(0, "sec((exp(x)-cos(x)))");
  }
}
