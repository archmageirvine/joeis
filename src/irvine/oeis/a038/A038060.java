package irvine.oeis.a038;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A038060 Number of trees with 3-colored nodes.
 * @author Sean A. Irvine
 */
public class A038060 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final Series<Q> mB = SQ.shift(Series.create(new A038059()), 1);
  private final Series<Q> mPairs = SQ.divide(SQ.subtract(SQ.square(mB), SQ.substitute(mB, 2)), Q.TWO);
  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ONE : mB.coeff(mN).subtract(mPairs.coeff(mN)).toZ();
  }
}
