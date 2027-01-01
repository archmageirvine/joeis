package irvine.oeis.a260;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A260894 G.f.: Sum_{n&gt;=0} x^n * Product_{k=1..n} (1 - x^(n+k))/(1 - x^k).
 * @author Gregory Morse
 */
public class A260894 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private int mN = -1;

  @Override
  public Z next() {
    Series<Z> g = RING.one();
    Z sum = ++mN == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      final Series<Z> h = RING.multiply(RING.oneMinusXToTheN(2L * k - 1), RING.oneMinusXToTheN(2L * k));
      g = RING.divide(RING.multiply(g, h), RING.square(RING.oneMinusXToTheN(k)));
      sum = sum.add(g.coeff(mN - k));
    }
    return sum;
  }
}
