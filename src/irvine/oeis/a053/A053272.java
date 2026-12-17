package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053272 Coefficients of the '6th-order' mock theta function lambda(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053272 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift(k); ++k) {
      series.add((k & 1) == 0);
      series.multiply(2 * k + 1, false);
      series.divide(k + 1, true);
    }
  }
}
