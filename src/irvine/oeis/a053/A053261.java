package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053261 Coefficients of the '5th-order' mock theta function psi_1(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053261 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift(1L * k * (k + 1) / 2); ++k) {
      series.add();
      series.multiply(k + 1, true);
    }
  }
}
