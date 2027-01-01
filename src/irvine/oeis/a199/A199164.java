package irvine.oeis.a199;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A199164 G.f.: exp( Sum_{n&gt;=1} (x^n/n) / [Sum_{k=0..n} C(n,k)^2*(-x)^k] ).
 * @author Gregory Morse
 */
public class A199164 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Series<Q> sum = RING.zero();
    for (int k = 1; k <= mN; ++k) {
      final List<Q> d = new ArrayList<>();
      for (int j = 0; j <= k; ++j) {
        final Z b = Binomial.binomial(k, j).square();
        d.add(new Q((j & 1) == 0 ? b : b.negate()));
      }
      sum = RING.add(sum, RING.divide(RING.monomial(new Q(1, k), k), RING.create(d)));
    }
    return RationalSeriesEnum.EXP.s(sum).coeff(mN).toZ();
  }
}
