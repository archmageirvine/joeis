package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012734 arctanh(arctanh(x)*arctan(x))=2/2!*x^2+448/6!*x^6+2380032/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012734 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012734() {
    super(0, 2, 4, "atanh((atanh(x)*atan(x)))");
  }
}
