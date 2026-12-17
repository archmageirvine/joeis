package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053266 Coefficients of the '5th-order' mock theta function Phi(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053266 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.addConstant(-1);
    series.divide(1, false);
    for (int k = 0; series.shift(5L * k * k); ++k) {
      series.add();
      series.divide(5 * k + 4, false);
      series.divide(5 * k + 6, false);
    }
  }
}
