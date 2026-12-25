package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of A(x) = Sum_{k &gt;= 0} (A(x)^k+d)^k*x^k/(1+t*x)^(k+1).
 * @author Gregory Morse
 */
public class ImplicitBinomialKernelSum extends Sequence0 {
  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Z mT;
  private final Series<Z> mD;
  private final List<Z> mValues = new ArrayList<>(List.of(Z.ONE));
  private final List<Series<Z>> mKernels = new ArrayList<>();
  private final Series<Z> mA = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return mValues.get(Math.toIntExact(n));
    }
  };
  private int mN = -1;

  /**
   * Construct the unit-constant solution.
   * @param d constant added to the kth power of A
   * @param t coefficient of x in the denominator
   */
  protected ImplicitBinomialKernelSum(final int d, final int t) {
    mD = RING.monomial(Z.valueOf(d), 0);
    mT = Z.valueOf(-t);
    mKernels.add(RING.one());
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    mKernels.add(RING.cache(RING.pow(RING.add(RING.pow(mA, mN), mD), mN)));
    Z sum = mT.pow(mN);
    for (int k = 1; k <= mN; ++k) {
      final Series<Z> kernel = mKernels.get(k);
      for (int j = 0; j <= mN - k; ++j) {
        sum = sum.add(kernel.coeff(mN - k - j).multiply(Binomial.binomial(k + (long) j, j)).multiply(mT.pow(j)));
      }
    }
    mValues.add(sum);
    return sum;
  }
}
