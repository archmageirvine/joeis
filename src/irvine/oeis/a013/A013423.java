package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013423 tan(arcsin(x)-tanh(x))=3/3!*x^3-7/5!*x^5+497/7!*x^7+18209/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013423 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013423() {
    super(0, 3, 2, "tan((asin(x)-tanh(x)))");
  }
}
