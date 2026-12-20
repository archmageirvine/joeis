package irvine.oeis.a047;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A047688 Denominators of coefficients in Taylor series for exp(sin(x)).
 * @author Sean A. Irvine
 */
public class A047688 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A047688() {
    super(0, "exp(sin(x))");
  }
}
