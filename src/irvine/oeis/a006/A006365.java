package irvine.oeis.a006;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A006365 Number of binary tree partitions.
 * @author Sean A. Irvine
 */
public class A006365 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private Series<Q> mA = SQ.one();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN > 0) {
      // The next Catalan factor first changes the coefficient of x^n.
      final Series<Q> s = SQ.sqrt(SQ.subtract(SQ.one(), SQ.multiply(SQ.shift(mA, mN), Q.FOUR)));
      mA = SQ.divide(SQ.multiply(mA, Q.TWO), SQ.add(SQ.one(), s));
    }
    return mA.coeff(mN).toZ();
  }
}
