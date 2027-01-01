package irvine.oeis.a221;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.PartialProductSeries;

/**
 * A221988 G.f.: Sum_{n&gt;=0} n! * (2*x)^n * Product_{k=1..n} (1 + k*x)/(1 + 2*k*x + 2*k^2*x^2).
 * @author Gregory Morse
 */
public class A221988 extends PartialProductSeries {

  @Override
  protected Series<Z> factor(final int k) {
    final Z c = Z.valueOf(k);
    return RING.divide(RING.create(c.multiply2(), c.square().multiply2()), RING.create(Z.ONE, c.multiply2(), c.square().multiply2()));
  }
}
