package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012600 E.g.f.: arcsin(arcsinh(x)*arcsin(x)) = 2/2!*x^2+208/6!*x^6+680832/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012600 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012600() {
    super(0, 2, 4, "asin((asinh(x)*asin(x)))");
  }
}
