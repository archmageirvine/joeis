package irvine.oeis.a398;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a397.A397210;

/**
 * A398575 Number of unlabeled 7-gonal cacti having n blocks.
 * @author Sean A. Irvine
 */
public class A398575 extends Sequence1 {

  private final Series<Q> mTrees = Series.create(new A397210());
  private final Series<Q> mCorrection = SeriesRing.SQ.subtract(SeriesRing.SQ.substitute(mTrees, 7), SeriesRing.SQ.pow(mTrees, 7));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return mTrees.coeff(mN).add(mCorrection.coeff(mN - 1).multiply(3).divide(7)).toZ();
  }
}
