package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012005 tanh(log(cos(x)))=-1/2!*x^2-2/4!*x^4+14/6!*x^6+568/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012005 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012005() {
    super(0, 2, 2, "tanh(log(cos(x)))");
  }
}
