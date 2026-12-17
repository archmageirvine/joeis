package irvine.oeis.a006;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A006304 Coefficients of the '2nd-order' mock theta function A(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A006304 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.divide(1, false);
    for (int k = 0; series.shift(k + 1); ++k) {
      series.add();
      series.multiply(2 * k + 2, true);
      series.divide(2 * k + 3, false);
    }
  }
}
