package irvine.oeis.a047;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A047686 Denominators of coefficients in Taylor series for log(tan(x)/x).
 * @author Sean A. Irvine
 */
public class A047686 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A047686() {
    super(0, 2, "log(tan(x)/x)");
  }
}
