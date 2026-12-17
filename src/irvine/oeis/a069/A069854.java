package irvine.oeis.a069;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A069854 Denominators of coefficients of expansion of sinh(x)/sin(x) (even powers only).
 * @author Sean A. Irvine
 */
public class A069854 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A069854() {
    super(0, 2, "(sinh(x)/x)/(sin(x)/x)");
  }
}
