package irvine.oeis.a004;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a007.A007332;

/**
 * A004048
 * @author Gregory Morse
 */
public class A004048 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final Series<Q> mThetaA2 = Series.create(new A004016());
  // The weight-7 expansion has two terms; its first positive coefficient vanishes.
  private final Series<Q> mS = SQ.add(SQ.pow(mThetaA2, 7),
    SQ.multiply(SQ.multiply(mThetaA2, Series.create(new A007332())), mThetaA2.coeff(1).multiply(-7)));
  private int mN = -1;

  @Override
  public Z next() {
    return mS.coeff(++mN).toZ();
  }
}
