package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053252 Coefficients of the '3rd-order' mock theta function chi(q).
 * @author Sean A. Irvine
 */
public class A053252 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.add();
    for (int k = 1; series.shift((long) k * k); ++k) {
      series.multiply(k, true);
      series.divide(3 * k, true);
      series.add();
    }
  }
}
