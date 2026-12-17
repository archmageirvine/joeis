package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013426 arcsinh(arcsin(x)-tanh(x))=3/3!*x^3-7/5!*x^5+497/7!*x^7-4471/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013426 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013426() {
    super(0, 3, 2, "asinh((asin(x)-tanh(x)))");
  }
}
