package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053275 Coefficients of the '7th-order' mock theta function F_0(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053275 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift(1L * k * k); ++k) {
      series.add();
      series.multiply(k + 1, false);
      series.divide(2 * k + 1, false);
      series.divide(2 * k + 2, false);
    }
  }
}
