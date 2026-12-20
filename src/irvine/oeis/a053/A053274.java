package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053274 Coefficients of the '6th-order' mock theta function gamma(q).
 * @author Sean A. Irvine
 */
public class A053274 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.add();
    for (int k = 1; series.shift((long) k * k); ++k) {
      series.multiply(k, false);
      series.divide(3 * k, false);
      series.add();
    }
  }
}
