package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Unit series satisfying Sum_{m &gt;= 0} (m*x*A(m*x)^s)^m exp(-m*x*A(m*x)^s)/m! = A(x).
 * @author Gregory Morse
 */
public class ImplicitWeightedExponentialSum extends Sequence0 {
  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mValues = new ArrayList<>(List.of(Z.ONE));
  private final List<Series<Z>> mPowers = new ArrayList<>();
  private final Series<Z> mBlock;
  private int mN = -1;

  /**
   * Construct the solution.
   * @param power exponent s of the dilated unit series
   */
  protected ImplicitWeightedExponentialSum(final int power) {
    final Series<Z> series = new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        return mValues.get(Math.toIntExact(n));
      }
    };
    mBlock = RING.cache(RING.pow(series, power));
    mPowers.add(RING.one());
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    mPowers.add(RING.cache(RING.multiply(mPowers.get(mN - 1), mBlock)));
    // After collecting powers of m*x*A(m*x)^s, dilation combines the m weights
    // into the finite difference of m^n, divided by k!, namely S(n,k).
    Z total = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      total = total.add(Functions.STIRLING2.z(mN, k).multiply(mPowers.get(k).coeff(mN - k)));
    }
    mValues.add(total);
    return total;
  }
}
