package irvine.oeis.a182;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.PartialProductSeries;

/**
 * A182507 G.f.: Sum_{n&gt;=0} n! * 2^(n*(n-1)/2) * x^n / Product_{k=1..n} (1 + k*2^k*x).
 * @author Gregory Morse
 */
public class A182507 extends PartialProductSeries {

  @Override
  protected Series<Z> factor(final int k) {
    final Z c = Z.TWO.pow(k - 1).multiply(k);
    return RING.divide(RING.create(c), RING.onePlusXToTheN(c.multiply(Z.TWO), 1));
  }
}
