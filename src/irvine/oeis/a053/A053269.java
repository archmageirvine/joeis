package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053269 Coefficients of the '6th-order' mock theta function psi(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053269 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.divide(1, true);
    for (int k = 0; series.shift((k + 1L) * (k + 1)); ++k) {
      series.add((k & 1) == 0);
      series.multiply(2 * k + 1, false);
      series.divide(2 * k + 2, true);
      series.divide(2 * k + 3, true);
    }
  }
}
