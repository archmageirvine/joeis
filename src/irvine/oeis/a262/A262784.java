package irvine.oeis.a262;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A262784 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} A(x)^n * (x^n/n) / (1 + x^n) ).
 * @author Gregory Morse
 */
public class A262784 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Q.ONE);
      return Z.ONE;
    }
    final Series<Q> f = RING.create(mA);
    Series<Q> sum = RING.zero();
    for (int k = 1; k <= n; ++k) {
      final Series<Q> g = RING.divide(RING.shift(RING.pow(f, k), k), RING.onePlusXToTheN(k));
      sum = RING.add(sum, RING.divide(g, new Q(k)));
    }
    final Q c = RationalSeriesEnum.EXP.s(sum).coeff(n);
    mA.add(c);
    return c.toZ();
  }
}
