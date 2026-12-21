package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Solve 1 = Sum_{k&gt;=0} (-x)^k A(x)^e(k), with e(0) = 1.
 * @author Gregory Morse
 */
public class AlternatingPowerSeries extends Sequence0 {

  private final List<Z> mCoefficients = new ArrayList<>();
  private final Series<Z> mA = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return n < 0 ? Z.ZERO : mCoefficients.get(Math.toIntExact(n));
    }
  };
  private final Sequence mExponents;
  private final Map<Long, Series<Z>> mPowers = new HashMap<>();
  private final List<Series<Z>> mTerms = new ArrayList<>();

  /**
   * Construct the series.
   * @param exponents exponents starting with e(0) = 1
   */
  public AlternatingPowerSeries(final Sequence exponents) {
    mExponents = exponents.skip();
  }

  @Override
  public Z next() {
    final int n = mCoefficients.size();
    Z sum = Z.ONE;
    if (n > 0) {
      mTerms.add(mPowers.computeIfAbsent(mExponents.next().longValueExact(), e -> SeriesRing.SZ.pow(mA, e)));
      sum = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        final Z term = mTerms.get(k - 1).coeff(n - k);
        sum = (k & 1) == 1 ? sum.add(term) : sum.subtract(term);
      }
    }
    mCoefficients.add(sum);
    return sum;
  }
}
