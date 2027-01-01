package irvine.oeis.a193;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A193197 G.f.: A(x) = Sum_{n&gt;=0} x^(n^2) / Product_{k=1..n} (1 - x^k)^n.
 * @author Gregory Morse
 */
public class A193197 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private int mN = -1;

  @Override
  public Z next() {
    Series<Z> g = RING.one();
    Z sum = ++mN == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= mN / k; ++k) {
      g = RING.divide(g, RING.oneMinusXToTheN(k));
      sum = sum.add(RING.pow(g, k).coeff(mN - k * k));
    }
    return sum;
  }
}
