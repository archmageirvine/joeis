package irvine.oeis.a000;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A000485 Number of partially labeled trees with n nodes (4 of which are labeled).
 * @author Sean A. Irvine
 */
public class A000485 extends A000081 {

  private static final SeriesRing<Z> SERIES = SeriesRing.SZ;
  private final Series<Z> mB = rootedTrees();
  private final Series<Z> mNumerator = SERIES.multiply(SERIES.pow(mB, 4), SERIES.substitute(Polynomial.create(16, -19, 6), mB));
  private final Series<Z> mGf = SERIES.divide(mNumerator, SERIES.pow(SERIES.subtract(SERIES.one(), mB), 5));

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
