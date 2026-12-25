package irvine.oeis.gf;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Compose the series x/(1-x^r) over the positive odd r.
 * @author Gregory Morse
 */
public class OddGeometricCompositions extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final boolean mAscending;
  private int mN = 0;
  private int mLimit = 0;
  private Series<Z> mSeries;

  /**
   * Choose the order of the outer substitutions.
   * @param ascending true to apply the smallest exponent first
   */
  protected OddGeometricCompositions(final boolean ascending) {
    mAscending = ascending;
  }

  @Override
  public Z next() {
    if (++mN > mLimit) {
      mLimit = 2 * mN;
      mSeries = RING.monomial(1);
      for (int j = 1; j < mLimit; j += 2) {
        final int r = mAscending ? j : mLimit - j;
        mSeries = RING.divide(mSeries, RING.subtract(RING.one(), RING.pow(mSeries, r)));
        // Materialize the coefficients, keeping only the relevant degree.
        final Z[] coefficients = new Z[mLimit + 1];
        for (int k = 0; k <= mLimit; ++k) {
          coefficients[k] = mSeries.coeff(k);
        }
        mSeries = RING.create(coefficients);
      }
    }
    return mSeries.coeff(mN);
  }
}
