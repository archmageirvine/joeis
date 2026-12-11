package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * Coefficients of (p+1)*A(x) = 1 + x + p*A(x*A(x)).
 * @author Gregory Morse
 */
public class WeightedCompositionSequence extends MemorySequence {

  private static final SeriesRing<Z> SZ = SeriesRing.SZ;
  private final int mWeight;
  private final List<Series<Z>> mPowers = new ArrayList<>(List.of(SZ.one()));
  private final Series<Z> mSeries = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return a(Math.toIntExact(n));
    }
  };

  /**
   * Construct the sequence with A(0)=1.
   * @param weight the parameter p
   */
  protected WeightedCompositionSequence(final int weight) {
    mWeight = weight;
  }

  @Override
  protected Z computeNext() {
    final int n = size();
    if (n <= 1) {
      return Z.ONE;
    }
    // The j=n summand on the right is p*a(n), which cancels.
    while (mPowers.size() < n) {
      mPowers.add(SZ.pow(mSeries, (long) mPowers.size()));
    }
    Z total = Z.ZERO;
    for (int j = 1; j < n; ++j) {
      total = total.add(a(j).multiply(mPowers.get(j).coeff(n - j)));
    }
    return total.multiply(mWeight);
  }
}
