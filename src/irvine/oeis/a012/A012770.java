package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012770 -log(cosh(x)*cos(x))=-4/4!*x^4-544/8!*x^8-707584/12!*x^12...
 * @author Sean A. Irvine
 */
public class A012770 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012770() {
    super(0, 4, 4, "-log((cosh(x)*cos(x)))");
  }
}
