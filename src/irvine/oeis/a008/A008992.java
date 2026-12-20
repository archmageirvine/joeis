package irvine.oeis.a008;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A008992 Denominators of coefficients in expansion of sqrt(sin(x)/x) (even powers only).
 * @author Sean A. Irvine
 */
public class A008992 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A008992() {
    super(0, 2, new A008991().s());
  }
}
