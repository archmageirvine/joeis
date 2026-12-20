package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053267 Coefficients of the '5th-order' mock theta function Psi(q).
 * @author Sean A. Irvine
 */
public class A053267 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.divide(2, false);
    series.add();
    series.addConstant(-1);
    for (int k = 1; series.shift(5L * k * k); ++k) {
      series.divide(5 * k - 2, false);
      series.divide(5 * k + 2, false);
      series.add();
    }
  }
}
