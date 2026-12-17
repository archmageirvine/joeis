package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013454 cos(tan(x)-tanh(x))=1-160/6!*x^6-261120/10!*x^10+3942400/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013454 extends EgfSequence {

  /** Construct the sequence. */
  public A013454() {
    super(0, 2, "cos((tan(x)-tanh(x)))");
  }
}
