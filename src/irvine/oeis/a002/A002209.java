package irvine.oeis.a002;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A002209 Denominators of coefficients for numerical integration.
 * @author Sean A. Irvine
 */
public class A002209 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A002209() {
    super(0, "1/((1-x)*(-log(1-x)/x))");
  }
}
