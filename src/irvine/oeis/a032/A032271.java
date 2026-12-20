package irvine.oeis.a032;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.ProxySeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A032271 Shifts left under "DIJ" (bracelet, indistinct, labeled) transform, with a(1) = 1.
 * @author Sean A. Irvine
 */
public class A032271 extends Sequence1 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final ProxySeries<Q> mA = Series.createProxy();
  private int mN = 0;

  /** Construct the sequence. */
  public A032271() {
    mA.set(SQ.zero());
    final Series<Q> p = SQ.add(mA, SQ.divide(SQ.square(mA), Q.TWO));
    final Series<Q> dij = SQ.divide(SQ.subtract(p, RationalSeriesEnum.LOG1P.s(SQ.negate(mA))), Q.TWO);
    mA.set(SQ.integrate(SQ.add(SQ.one(), dij)));
    mA.coeff(0);
  }

  @Override
  public Z next() {
    return mA.coeff(++mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
