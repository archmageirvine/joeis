package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053276 Coefficients of the '7th-order' mock theta function F_1(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053276 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.divide(1, false);
    for (int k = 0; series.shift((k + 1L) * (k + 1)); ++k) {
      series.add();
      series.multiply(k + 1, false);
      series.divide(2 * k + 2, false);
      series.divide(2 * k + 3, false);
    }
  }
}
