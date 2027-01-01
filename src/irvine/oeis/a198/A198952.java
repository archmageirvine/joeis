package irvine.oeis.a198;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.PartialProductSeries;

/**
 * A198952 G.f.: Sum_{n&gt;=0} n! * 3^(n*(n-1)/2) * x^n / Product_{k=1..n} (1 + k*3^k*x).
 * @author Gregory Morse
 */
public class A198952 extends PartialProductSeries {

  @Override
  protected Series<Z> factor(final int k) {
    final Z c = Z.THREE.pow(k - 1).multiply(k);
    return RING.divide(RING.create(c), RING.onePlusXToTheN(c.multiply(Z.THREE), 1));
  }
}
