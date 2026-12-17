package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012612 arcsin(arcsinh(x)*tan(x))=2/2!*x^2+4/4!*x^4+230/6!*x^6+3848/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012612 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012612() {
    super(0, 2, 2, "asin((asinh(x)*tan(x)))");
  }
}
