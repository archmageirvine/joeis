package irvine.oeis.a221;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A221094 O.g.f.: Sum_{n&gt;=0} n!^2 * x^n / Product_{k=1..n} (1 + k*(n-k+1)*x).
 * @author Gregory Morse
 */
public class A221094 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int n = 0; n <= mN; ++n) {
      Series<Z> den = RING.one();
      for (int k = 1; k <= n; ++k) {
        den = RING.multiply(den, RING.onePlusXToTheN(Z.valueOf((long) k * (n - k + 1)), 1));
      }
      sum = sum.add(RING.inverse(den).coeff(mN - n).multiply(Functions.FACTORIAL.z(n).square()));
    }
    return sum;
  }
}
