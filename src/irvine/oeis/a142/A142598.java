package irvine.oeis.a142;

import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A142598 Antidiagonal triangle sequence of coefficient expansion of the general prime product polynomial: f(x,n) = (1 + t^2)/Product_{i=1..n} (1 - t^prime(i + 1)).
 * @author Sean A. Irvine
 */
public class A142598 extends Sequence1 {

  private static final SeriesRing<Z> SZ = SeriesRing.SZ;
  private static final Series<Z> S2 = Series.create(1, 0, 1);
  private int mN = 0;
  private int mM = -1;
  private final MemoryFunction1<Series<Z>> mDen = new MemoryFunction1<>() {
    @Override
    protected Series<Z> compute(final int n) {
      return n == 0 ? SZ.one() : SZ.multiply(get(n - 1), SZ.oneMinusXToTheN(Functions.PRIME.l(n + 1)));
    }
  };
  private final MemoryFunction1<Series<Z>> mB = new MemoryFunction1<>() {
    @Override
    protected Series<Z> compute(final int n) {
      return SZ.divide(S2, mDen.get(n));
    }
  };

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return mB.get(mN - mM + 1).coeff(mM);
  }
}
