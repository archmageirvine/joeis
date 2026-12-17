package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053265 Coefficients of the '5th-order' mock theta function F_1(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053265 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.divide(1, false);
    for (int k = 0; series.shift(2L * k * (k + 1)); ++k) {
      series.add();
      series.divide(2 * k + 3, false);
    }
  }
}
