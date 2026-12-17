package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013511 tanh(sec(x)-sech(x))=2/2!*x^2-118/6!*x^6-29998/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013511 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013511() {
    super(0, 2, 4, "tanh((sec(x)-sech(x)))");
  }
}
