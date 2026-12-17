package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012242 log(cos(tanh(x)))=-1/2!*x^2+6/4!*x^4-72/6!*x^6+1456/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012242 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012242() {
    super(0, 2, 2, "log(cos(tanh(x)))");
  }
}
