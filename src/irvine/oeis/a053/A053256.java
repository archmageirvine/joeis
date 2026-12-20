package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053256 Coefficients of the '5th-order' mock theta function f_0(q).
 * @author Sean A. Irvine
 */
public class A053256 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.add();
    for (int k = 1; series.shift((long) k * k); ++k) {
      series.divide(k, true);
      series.add();
    }
  }
}
