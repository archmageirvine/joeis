package irvine.oeis.a179;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A179325 G.f.: A(x) = x*exp( Sum_{n&gt;=1} A(A(x)^n)/n ).
 * @author Gregory Morse
 */
public class A179325 extends Sequence1 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Q.ZERO);
      mA.add(Q.ONE);
      return Z.ONE;
    }
    final Series<Q> f = RING.create(mA);
    Series<Q> sum = RING.zero();
    for (int k = 1; k < n; ++k) {
      final Series<Q> g = RING.substitute(f, RING.pow(f, k));
      sum = RING.add(sum, RING.divide(g, new Q(k)));
    }
    final Q c = RationalSeriesEnum.EXP.s(sum).coeff(n - 1);
    mA.add(c);
    return c.toZ();
  }
}
