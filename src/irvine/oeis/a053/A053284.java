package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053284 Coefficients of the '10th-order' mock theta function chi(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053284 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.divide(1, true);
    for (int k = 0; series.shift((k + 1L) * (k + 1)); ++k) {
      series.add((k & 1) == 0);
      series.divide(2 * k + 2, true);
      series.divide(2 * k + 3, true);
    }
  }
}
