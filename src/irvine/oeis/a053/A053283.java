package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053283 Coefficients of the '10th-order' mock theta function X(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053283 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift(1L * k * k); ++k) {
      series.add((k & 1) == 0);
      series.divide(2 * k + 1, true);
      series.divide(2 * k + 2, true);
    }
  }
}
