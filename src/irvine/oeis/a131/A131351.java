package irvine.oeis.a131;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A131351 G.f.: A(x) = 1 + Sum_{n&gt;=1} x^n*[ Product_{k=1..n} F_k(x) ] where F_n(x) = 1 + x*F_n(x)^n.
 * @author Gregory Morse
 */
public class A131351 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private int mN = -1;

  @Override
  public Z next() {
    Z sum = ++mN == 0 ? Z.ONE : Z.ZERO;
    Series<Z> g = RING.one();
    for (int k = 1; k <= mN; ++k) {
      final List<Z> b = new ArrayList<>();
      for (int j = 0; j <= mN - k; ++j) {
        b.add(Binomial.binomial((long) k * j, j).divide((long) (k - 1) * j + 1));
      }
      g = RING.cache(RING.multiply(g, RING.create(b)));
      sum = sum.add(g.coeff(mN - k));
    }
    return sum;
  }
}
