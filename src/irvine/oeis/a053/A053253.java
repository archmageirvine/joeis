package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053253 Coefficients of the '3rd-order' mock theta function omega(q).
 * @author Sean A. Irvine
 */
public class A053253 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift(2L * k * (k + 1)); ++k) {
      series.divide(2 * k + 1, false);
      series.divide(2 * k + 1, false);
      series.add();
    }
  }
}
