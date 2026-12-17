package irvine.oeis.a053;

import irvine.oeis.gf.MockThetaSequence;

/**
 * A053260 Coefficients of the '5th-order' mock theta function psi_0(q).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053260 extends MockThetaSequence {

  @Override
  protected void expand(final Expansion series) {
    for (int k = 0; series.shift((k + 1L) * (k + 2) / 2); ++k) {
      series.add();
      series.multiply(k + 1, true);
    }
  }
}
