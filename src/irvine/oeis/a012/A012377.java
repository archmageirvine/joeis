package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012377 arcsin(tan(x)*arcsin(x))=2/2!*x^2+12/4!*x^4+310/6!*x^6+15960/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012377 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012377() {
    super(0, 2, 2, "asin((tan(x)*asin(x)))");
  }
}
