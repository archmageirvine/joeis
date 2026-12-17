package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053281 Coefficients of the '10th-order' mock theta function phi(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053281 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.divide(1, false);
    for (int k = 0; series.shift(1L * k * (k + 1) / 2); ++k) {
      series.add();
      series.divide(2 * k + 3, false);
    }
  }
}
