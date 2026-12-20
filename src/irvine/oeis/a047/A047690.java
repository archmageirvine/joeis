package irvine.oeis.a047;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A047690 Denominators of coefficients in Taylor series for exp(cos(x)-1).
 * @author Sean A. Irvine
 */
public class A047690 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A047690() {
    super(0, 2, "exp(cos(x)-1)");
  }
}
