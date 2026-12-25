package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A096537 E.g.f.: A(x) = exp(x*exp(2*x*exp(3*x*exp(...exp(n*x*exp(...))...)))), for n&gt;=1.
 * @author Sean A. Irvine
 */
public class A096537 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    Series<Q> a = RationalSeriesEnum.EXP.s();
    for (long k = 1; k <= mN; ++k) {
      a = RationalSeriesEnum.EXP.s(SQ.multiply(SQ.shift(a, 1), Q.valueOf(mN - k + 1)));
    }
    return a.coeff(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
