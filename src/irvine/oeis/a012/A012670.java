package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012670 arctan(tanh(x)*tan(x))=2/2!*x^2-128/6!*x^6+253952/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012670 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012670() {
    super(0, 2, 4, "atan((tanh(x)*tan(x)))");
  }
}
