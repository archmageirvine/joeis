package irvine.oeis.a006;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001190;

/**
 * A006961 Number of mappings from n points to themselves with in-degree &lt;= 2.
 * @author Sean A. Irvine
 */
public class A006961 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final Series<Q> mTrees = Series.create((Sequence) new A001190());
  private Series<Q> mProduct = SQ.one();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN > 0) {
      mProduct = SQ.divide(mProduct, SQ.subtract(SQ.one(), SQ.substitute(mTrees, mN)));
    }
    return mProduct.coeff(mN).toZ();
  }
}
