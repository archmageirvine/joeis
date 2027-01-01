package irvine.oeis.a180;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A180654 E.g.f.: A(x) = Sum_{n&gt;=0} log( Sum_{k=0..n} C(n,k)^2*x^k )^n*x^n/(n!*n^n).
 * @author Gregory Morse
 */
public class A180654 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private int mN = -1;

  @Override
  public Z next() {
    Q sum = ++mN == 0 ? Q.ONE : Q.ZERO;
    for (int k = 1; k <= mN; ++k) {
      final List<Q> b = new ArrayList<>();
      b.add(Q.ZERO);
      for (int j = 1; j <= k; ++j) {
        b.add(new Q(Binomial.binomial(k, j).square()));
      }
      final Series<Q> g = RationalSeriesEnum.LOG1P.s(RING.create(b));
      sum = sum.add(RING.pow(g, k).coeff(mN).divide(Z.valueOf(k).pow(k).multiply(Functions.FACTORIAL.z(k))));
    }
    return sum.multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
