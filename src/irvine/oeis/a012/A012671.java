package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012671 sinh(tanh(x)*tan(x))=2/2!*x^2+232/6!*x^6+405152/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012671 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012671() {
    super(0, 2, 4, "sinh((tanh(x)*tan(x)))");
  }
}
