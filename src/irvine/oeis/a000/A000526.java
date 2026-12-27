package irvine.oeis.a000;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A000526 Number of partially labeled trees with n nodes (5 of which are labeled).
 * @author Sean A. Irvine
 */
public class A000526 extends A000081 {

  private static final SeriesRing<Z> SERIES = SeriesRing.SZ;
  private final Series<Z> mB = rootedTrees();
  private final Series<Z> mNumerator = SERIES.multiply(SERIES.pow(mB, 5), SERIES.substitute(Polynomial.create(125, -204, 118, -24), mB));
  private final Series<Z> mGf = SERIES.divide(mNumerator, SERIES.pow(SERIES.subtract(SERIES.one(), mB), 7));

  {
    setOffset(5);
    super.next();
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
