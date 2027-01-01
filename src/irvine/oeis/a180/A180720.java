package irvine.oeis.a180;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A180720 G.f: A(x) = exp(Sum_{n&gt;=1} A(L(n)*x)^n*x^n/n) = exp(Sum_{n&gt;=1} L(n)*x^n/n) where L(n) = A180721(n).
 * @author Gregory Morse
 */
public class A180720 extends Sequence0 {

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
    final Series<Q> derivative = RING.divide(RING.diff(f), f);
    for (int k = 1; k <= n; ++k) {
      // At k = n only the constant term of f contributes.
      final Q scale = k == n ? Q.ZERO : derivative.coeff(k - 1);
      final Series<Q> g = RING.substitute(f, RING.monomial(scale, 1));
      sum = RING.add(sum, RING.divide(RING.shift(RING.pow(g, k), k), new Q(k)));
    }
    final Q c = RationalSeriesEnum.EXP.s(sum).coeff(n);
    mA.add(c);
    return c.toZ();
  }
}
