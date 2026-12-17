package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053264 Coefficients of the '5th-order' mock theta function F_0(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053264 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift(2L * k * k); ++k) {
      series.add();
      series.divide(2 * k + 1, false);
    }
  }
}
