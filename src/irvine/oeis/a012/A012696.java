package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012696 arctan(tanh(x)*tanh(x))=2/2!*x^2-16/4!*x^4+32/6!*x^6+18944/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012696 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012696() {
    super(0, 2, 2, "atan((tanh(x)^2))");
  }
}
