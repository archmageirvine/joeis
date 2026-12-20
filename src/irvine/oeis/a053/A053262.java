package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053262 Coefficients of the 5th-order mock theta function chi_0(q).
 * @author Sean A. Irvine
 */
public class A053262 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.addConstant(1);
    series.shift(1);
    series.divide(1, false);
    series.add();
    for (int k = 1; series.shift(2L * k + 1); ++k) {
      series.multiply(k, false);
      series.divide(2 * k, false);
      series.divide(2 * k + 1, false);
      series.add();
    }
  }
}
