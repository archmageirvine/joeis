package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053258 Coefficients of the '5th-order' mock theta function phi_0(q).
 * @author Sean A. Irvine
 */
public class A053258 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    series.add();
    for (int k = 1; series.shift((long) k * k); ++k) {
      series.multiply(2 * k - 1, true);
      series.add();
    }
  }
}
