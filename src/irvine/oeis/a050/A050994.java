package irvine.oeis.a050;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A050994 Reduced numerators of series expansion for integrand in Renyi's parking constant.
 * @author Sean A. Irvine
 */
public class A050994 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  // The integrand is exp(2 * integral((exp(-x)-1)/x)).
  private final Series<Q> mSeries = RationalSeriesEnum.EXP.s(SQ.multiply(SQ.integrate(SQ.shift(SQ.subtract(RationalSeriesEnum.EXP.s(SQ.negate(SQ.x())), SQ.one()), -1)), Q.TWO));
  private int mN = -1;

  protected Z select(final Q n) {
    return n.num();
  }

  @Override
  public Z next() {
    return select(mSeries.coeff(++mN));
  }
}
