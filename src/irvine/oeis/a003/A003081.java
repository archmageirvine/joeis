package irvine.oeis.a003;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A003081 Number of triangular cacti with 2n+1 nodes (n triangles).
 * @author Sean A. Irvine
 */
public class A003081 extends Sequence0 {

  private final Series<Q> mTrees = Series.create(new A003080());
  private final Series<Q> mCorrection = SeriesRing.SQ.subtract(SeriesRing.SQ.substitute(mTrees, 3), SeriesRing.SQ.pow(mTrees, 3));
  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ONE : mTrees.coeff(mN).add(mCorrection.coeff(mN - 1).divide(3)).toZ();
  }
}
