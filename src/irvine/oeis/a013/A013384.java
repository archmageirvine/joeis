package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013384 sinh(sin(x)-tanh(x))=1/3!*x^3-15/5!*x^5+271/7!*x^7-7655/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013384 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013384() {
    super(0, 3, 2, "sinh((sin(x)-tanh(x)))");
  }
}
