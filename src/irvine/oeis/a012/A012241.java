package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012241 log(cos(arcsinh(x))) = -1/2!*x^2+2/4!*x^4-40/6!*x^6+1360/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012241 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012241() {
    super(0, 2, 2, "log(cos(asinh(x)))");
  }
}
