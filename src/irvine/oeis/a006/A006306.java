package irvine.oeis.a006;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A006306 Coefficients of the '2nd-order' mock theta function mu(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A006306 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift(1L * k * k); ++k) {
      series.add((k & 1) == 0);
      series.multiply(2 * k + 1, false);
      series.divide(2 * k + 2, true);
      series.divide(2 * k + 2, true);
    }
  }
}
