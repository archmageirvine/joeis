package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013452 sin(tan(x)-tanh(x))=4/3!*x^3+544/7!*x^7-17920/9!*x^9+707584/11!*x^11...
 * @author Sean A. Irvine
 */
public class A013452 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013452() {
    super(0, 3, 2, "sin((tan(x)-tanh(x)))");
  }
}
