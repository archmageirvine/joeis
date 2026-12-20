package irvine.oeis.a002;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a079.A079006;

/**
 * A002103 Coefficients of expansion of Jacobi nome q in certain powers of (1/2)*(1 - sqrt(k')) / (1 + sqrt(k')).
 * @author Sean A. Irvine
 */
public class A002103 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final Series<Q> mInverse = SQ.reversion(SQ.shift(SQ.substitute(Series.create(new A079006()), 4), 1));
  private long mN = -3;

  @Override
  public Z next() {
    mN += 4;
    return mInverse.coeff(mN).toZ();
  }
}
