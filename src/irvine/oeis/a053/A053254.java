package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053254 Coefficients of the '3rd-order' mock theta function nu(q).
 * @author Sean A. Irvine
 */
public class A053254 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift((long) k * (k + 1)); ++k) {
      series.divide(2 * k + 1, true);
      series.add();
    }
  }
}
