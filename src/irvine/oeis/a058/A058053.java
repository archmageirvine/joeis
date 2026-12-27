package irvine.oeis.a058;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A058053 Number of 3-rowed binary matrices with n ones and no zero columns, up to row and column permutation.
 * @author Sean A. Irvine
 */
public class A058053 extends Sequence0 {

  // Every nonempty column contributes at least one 1, so at weight n
  // the n-column bound is automatic. Set the column variable to 1
  // after removing the factor for empty columns.
  private final Series<Z> mGf;
  private int mN = -1;

  {
    Series<Z> den = SeriesRing.SZ.one();
    for (final int k : new int[] {1, 2, 2, 3, 3, 4, 6}) {
      den = SeriesRing.SZ.multiply(den, SeriesRing.SZ.oneMinusXToTheN(k));
    }
    mGf = SeriesRing.SZ.divide(Series.create(1, 0, 0, 1, 1, 1, 1, 0, 0, 1), den);
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN);
  }
}
