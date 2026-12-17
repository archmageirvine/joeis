package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012370 arcsinh(tan(x)*sin(x))=2/2!*x^2+4/4!*x^4-58/6!*x^6-1976/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012370 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012370() {
    super(0, 2, 2, "asinh((tan(x)*sin(x)))");
  }
}
