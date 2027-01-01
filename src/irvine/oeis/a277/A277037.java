package irvine.oeis.a277;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A277037 G.f.: exp( Sum_{n&gt;=1} [Sum_{k&gt;=1} k^n * 2^(n*k) * x^k]^n / n ), a power series in x with integer coefficients.
 * @author Gregory Morse
 */
public class A277037 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Series<Q> sum = RING.zero();
    for (int k = 1; k <= mN; ++k) {
      final List<Q> b = new ArrayList<>();
      b.add(Q.ZERO);
      for (int j = 1; j <= mN - k + 1; ++j) {
        b.add(new Q(Z.valueOf(j).pow(k).shiftLeft((long) j * k)));
      }
      sum = RING.add(sum, RING.divide(RING.pow(RING.create(b), k), new Q(k)));
    }
    return RationalSeriesEnum.EXP.s(sum).coeff(mN).toZ();
  }
}
