package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012683 arcsinh(tanh(x)*arctan(x))=2/2!*x^2-16/4!*x^4+200/6!*x^6+1024/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012683 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012683() {
    super(0, 2, 2, "asinh((tanh(x)*atan(x)))");
  }
}
