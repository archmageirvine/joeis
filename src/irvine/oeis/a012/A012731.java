package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012731 arctan(arctanh(x)*arctan(x))=2/2!*x^2-32/6!*x^6+283392/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012731 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012731() {
    super(0, 2, 4, "atan((atanh(x)*atan(x)))");
  }
}
