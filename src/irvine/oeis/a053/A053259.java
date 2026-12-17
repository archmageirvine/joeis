package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053259 Coefficients of the '5th-order' mock theta function phi_1(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053259 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift((k + 1L) * (k + 1)); ++k) {
      series.add();
      series.multiply(2 * k + 1, true);
    }
  }
}
