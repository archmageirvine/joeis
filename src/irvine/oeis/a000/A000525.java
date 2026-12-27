package irvine.oeis.a000;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A000525 Number of partially labeled rooted trees with n nodes (4 of which are labeled).
 * @author Sean A. Irvine
 */
public class A000525 extends A000081 {

  private static final SeriesRing<Z> SERIES = SeriesRing.SZ;
  private final Series<Z> mB = rootedTrees();
  private final Series<Z> mNumerator = SERIES.multiply(SERIES.pow(mB, 4), SERIES.substitute(Polynomial.create(64, -79, 36, -6), mB));
  private final Series<Z> mGf = SERIES.divide(mNumerator, SERIES.pow(SERIES.subtract(SERIES.one(), mB), 7));

  {
    setOffset(4);
    super.next();
    super.next();
    super.next();
    super.next();
  }

  @Override
  public Z next() {
    final int n = size();
    super.next();
    return mGf.coeff(n);
  }
}
