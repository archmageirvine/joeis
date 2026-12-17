package irvine.oeis.a071;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A071968 Denominators of coefficients of expansion of arctan(x)^2 = x^2-2/3*x^4+23/45*x^6-44/105*x^8+563/1575*x^10-3254/10395*x^12+ ...
 * @author Sean A. Irvine
 */
public class A071968 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A071968() {
    super(0, 2, "atan(x)^2");
  }
}
