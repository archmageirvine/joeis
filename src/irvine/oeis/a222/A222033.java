package irvine.oeis.a222;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.PartialProductSeries;

/**
 * A222033 G.f.: Sum_{n&gt;=0} Product_{k=1..n} (1 - 1/(1+k*x)^3).
 * @author Gregory Morse
 */
public class A222033 extends PartialProductSeries {

  @Override
  protected Series<Z> factor(final int k) {
    final Z c = Z.valueOf(k);
    return RING.divide(RING.create(c.multiply(3), c.square().multiply(3), c.pow(3)), RING.pow(RING.onePlusXToTheN(c, 1), 3));
  }
}
