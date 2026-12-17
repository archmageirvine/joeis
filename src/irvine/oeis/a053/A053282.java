package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053282 Coefficients of the '10th-order' mock theta function psi(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053282 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.divide(1, false);
    for (int k = 0; series.shift((k + 1L) * (k + 2) / 2); ++k) {
      series.add();
      series.divide(2 * k + 3, false);
    }
  }
}
