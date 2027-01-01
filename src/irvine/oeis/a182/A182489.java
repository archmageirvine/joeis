package irvine.oeis.a182;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.PartialProductSeries;

/**
 * A182489 G.f.: Sum_{n&gt;=0} x^n / Product_{k=1..n} (1 - k*2^k*x).
 * @author Gregory Morse
 */
public class A182489 extends PartialProductSeries {

  @Override
  protected Series<Z> factor(final int k) {
    return RING.inverse(RING.oneMinusXToTheN(Z.valueOf(k).shiftLeft(k), 1));
  }
}
