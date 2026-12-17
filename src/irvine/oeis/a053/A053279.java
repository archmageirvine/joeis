package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053279 A '7th-order' mock theta function.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053279 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.divide(2, false);
    series.divide(5, false);
    for (int k = 0; series.shift(7L * k * (k + 1)); ++k) {
      series.add();
      series.divide(7 * k + 9, false);
      series.divide(7 * k + 12, false);
    }
  }
}
