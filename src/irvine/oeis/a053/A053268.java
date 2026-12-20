package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053268 Coefficients of the '6th-order' mock theta function phi(q).
 * @author Sean A. Irvine
 */
public class A053268 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.add();
    for (int k = 1; series.shift((long) k * k); ++k) {
      series.multiply(2 * k - 1, false);
      series.divide(2 * k - 1, true);
      series.divide(2 * k, true);
      series.add((k & 1) == 0);
    }
  }
}
