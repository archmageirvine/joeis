package irvine.oeis.a221;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.PartialProductSeries;

/**
 * A221973 G.f.: Sum_{n&gt;=0} n! * x^n * Product_{k=1..n} (3 + k*x)/(1 + 3*k*x + k^2*x^2).
 * @author Gregory Morse
 */
public class A221973 extends PartialProductSeries {

  @Override
  protected Series<Z> factor(final int k) {
    final Z c = Z.valueOf(k);
    return RING.divide(RING.create(c.multiply(3), c.square()), RING.create(Z.ONE, c.multiply(3), c.square()));
  }
}
