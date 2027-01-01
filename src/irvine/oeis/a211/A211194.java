package irvine.oeis.a211;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.PartialProductSeries;

/**
 * A211194 G.f.: Sum_{n&gt;=0} n! * (x/2)^n * Product_{k=1..n} (3*k-1) / (1 + k*(3*k-1)/2*x).
 * @author Gregory Morse
 */
public class A211194 extends PartialProductSeries {

  @Override
  protected Series<Z> factor(final int k) {
    final Z c = Z.valueOf(k).multiply(3L * k - 1).divide2();
    return RING.divide(RING.create(c), RING.onePlusXToTheN(c, 1));
  }
}
