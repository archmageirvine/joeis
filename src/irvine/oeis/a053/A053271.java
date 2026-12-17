package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053271 Coefficients of the '6th-order' mock theta function sigma(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053271 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.divide(1, false);
    for (int k = 0; series.shift((k + 1L) * (k + 2) / 2); ++k) {
      series.add();
      series.multiply(k + 1, true);
      series.divide(2 * k + 3, false);
    }
  }
}
