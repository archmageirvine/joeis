package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012733 arcsinh(arctanh(x)*arctan(x))=2/2!*x^2+88/6!*x^6+353952/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012733 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012733() {
    super(0, 2, 4, "asinh((atanh(x)*atan(x)))");
  }
}
