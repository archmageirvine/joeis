package irvine.oeis.a000;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A000524 Number of rooted trees with n nodes, 2 of which are labeled.
 * @author Sean A. Irvine
 */
public class A000524 extends A000081 {

  private static final SeriesRing<Z> SERIES = SeriesRing.SZ;
  private final Series<Z> mB = rootedTrees();
  private final Series<Z> mNumerator = SERIES.multiply(SERIES.pow(mB, 2), SERIES.substitute(Polynomial.create(2, -1), mB));
  private final Series<Z> mGf = SERIES.divide(mNumerator, SERIES.pow(SERIES.subtract(SERIES.one(), mB), 3));

  {
    setOffset(2);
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
