package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012722 arcsinh(arctanh(x)*sin(x))=2/2!*x^2+4/4!*x^4-10/6!*x^6+1160/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012722 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012722() {
    super(0, 2, 2, "asinh((atanh(x)*sin(x)))");
  }
}
