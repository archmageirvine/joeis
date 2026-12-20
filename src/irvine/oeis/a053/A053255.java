package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053255 Coefficients of the '3rd-order' mock theta function rho(q).
 * @author Sean A. Irvine
 */
public class A053255 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift(2L * k * (k + 1)); ++k) {
      series.multiply(2 * k + 1, false);
      series.divide(6 * k + 3, false);
      series.add();
    }
  }
}
