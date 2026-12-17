package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053263 Coefficients of the '5th-order' mock theta function chi_1(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053263 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.divide(1, false);
    for (int k = 0; series.shift(k); ++k) {
      series.add();
      series.multiply(k + 1, false);
      series.divide(2 * k + 2, false);
      series.divide(2 * k + 3, false);
    }
  }
}
