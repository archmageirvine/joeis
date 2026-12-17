package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012728 sin(arctanh(x)*arctan(x))=2/2!*x^2+88/6!*x^6+112032/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012728 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012728() {
    super(0, 2, 4, "sin((atanh(x)*atan(x)))");
  }
}
