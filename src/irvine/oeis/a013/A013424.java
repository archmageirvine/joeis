package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013424 arctan(arcsin(x)-tanh(x))=3/3!*x^3-7/5!*x^5+497/7!*x^7-12031/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013424 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013424() {
    super(0, 3, 2, "atan((asin(x)-tanh(x)))");
  }
}
