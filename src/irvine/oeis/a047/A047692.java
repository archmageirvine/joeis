package irvine.oeis.a047;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A047692 Denominators of coefficients in Taylor series for exp(tan(x)).
 * @author Sean A. Irvine
 */
public class A047692 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A047692() {
    super(0, "exp(tan(x))");
  }
}
