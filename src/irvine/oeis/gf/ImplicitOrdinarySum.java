package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of an ordinary generating function A = 1 + Sum_{k&gt;=1} x^k F(k, x, A).
 * @author Gregory Morse
 */
public class ImplicitOrdinarySum extends Sequence0 {

  protected static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mCoefficients = new ArrayList<>();
  private final List<Series<Z>> mTerms = new ArrayList<>();
  private final Series<Z> mA = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return n < 0 ? Z.ZERO : mCoefficients.get(Math.toIntExact(n));
    }
  };
  private final BiFunction<Long, Series<Z>, Series<Z>> mTerm;

  /**
   * Construct the series.
   * @param term summand after removing its explicit factor x^k
   */
  protected ImplicitOrdinarySum(final BiFunction<Long, Series<Z>, Series<Z>> term) {
    mTerm = term;
  }

  @Override
  public Z next() {
    final int n = mCoefficients.size();
    Z sum = Z.ONE;
    if (n > 0) {
      mTerms.add(mTerm.apply((long) n, mA));
      sum = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        sum = sum.add(mTerms.get(k - 1).coeff(n - k));
      }
    }
    mCoefficients.add(sum);
    return sum;
  }
}
