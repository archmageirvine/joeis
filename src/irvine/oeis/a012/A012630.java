package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012630 arctanh(arcsinh(x)*arctan(x))=2/2!*x^2-12/4!*x^4+478/6!*x^6-30072/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012630 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012630() {
    super(0, 2, 2, "atanh((asinh(x)*atan(x)))");
  }
}
