package irvine.oeis.a397;

import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A397657 Triangle of triangles T(n,t,c) read by rows: number of functions f:{1..n}-&gt;{1..n} whose functional graph has maximal tail length (rho-height) exactly t and exactly c cyclic (periodic) points; n &gt;= 1, 0 &lt;= t &lt;= n-1, 1 &lt;= c &lt;= n.
 * @author Sean A. Irvine
 */
public class A397657 extends Sequence1 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final MemoryFunction1<Series<Q>> mE = new MemoryFunction1<>() {
    @Override
    protected Series<Q> compute(final int n) {
      return n == 0 ? SQ.x() : SQ.shift(RationalSeriesEnum.EXP.s(get(n - 1)), 1);
    }
  };
  private long mN = 0;
  private long mT = 0;
  private long mC = 0;

  @Override
  public Z next() {
    if (++mC > mN) {
      if (++mT >= mN) {
        ++mN;
        mT = 0;
      }
      mC = 1;
    }
    final Q s = SQ.pow(mE.get(mT), mC).coeff(mN);
    final Q t = mT == 0 ? Q.ZERO : SQ.pow(mE.get(mT - 1), mC).coeff(mN);
    return s.subtract(t).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
