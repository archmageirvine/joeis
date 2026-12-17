package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053273 Coefficients of the '6th-order' mock theta function 2 mu(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053273 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.addConstant(1);
    series.divide(1, true);
    for (int k = 0; series.shift(k + 1); ++k) {
      series.add((k & 1) == 0, k);
      series.add((k & 1) == 0);
      series.multiply(2 * k + 1, false);
      series.divide(k + 2, true);
    }
  }
}
