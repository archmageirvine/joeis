package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012551 arctanh(sinh(x)*tan(x))=2/2!*x^2+12/4!*x^4+382/6!*x^6+23352/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012551 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012551() {
    super(0, 2, 2, "atanh((sinh(x)*tan(x)))");
  }
}
