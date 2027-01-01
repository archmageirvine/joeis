package irvine.oeis.a404;

import irvine.math.MemoryFunction1;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A404033 Square array read by falling antidiagonals: T(n,k) = [x^n] sqrt((1 - k*x)/(1 - (k+4)*x)) for n &gt;= 0 and k &gt;= 1.
 * @author Sean A. Irvine
 */
public class A404033 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private long mN = 0;
  private long mM = -1;

  private final MemoryFunction1<Series<Q>> mB = new MemoryFunction1<>() {
    @Override
    protected Series<Q> compute(final int k) {
      return SQ.sqrt(SQ.divide(SQ.oneMinusXToTheN(Q.valueOf(k), 1), SQ.oneMinusXToTheN(Q.valueOf(k + 4), 1)));
    }
  };

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return mB.get(mN - mM + 1).coeff(mM).toZ();
  }
}
