package irvine.oeis.a338;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A338180 G.f.: Sum_{n&gt;=0} x^n * Product_{k=0..n-1} ( 1 + (1+x)^(2*n+k) ).
 * @author Gregory Morse
 */
public class A338180 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int n = 0; n <= mN; ++n) {
      Series<Z> prod = RING.one();
      for (int k = 0; k < n; ++k) {
        prod = RING.multiply(prod, RING.add(RING.one(), RING.pow(RING.onePlusXToTheN(1), 2L * n + k)));
      }
      sum = sum.add(prod.coeff(mN - n));
    }
    return sum;
  }
}
