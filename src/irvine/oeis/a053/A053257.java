package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053257 Coefficients of the '5th-order' mock theta function f_1(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053257 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift(1L * k * (k + 1)); ++k) {
      series.add();
      series.divide(k + 1, true);
    }
  }
}
