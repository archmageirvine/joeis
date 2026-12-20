package irvine.oeis.a002;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A002197 Numerators of coefficients for numerical integration.
 * @author Sean A. Irvine
 */
public class A002197 extends Sequence0 {

  private final Series<Q> mSeries = SeriesParser.parse("x/asin(x)");
  protected int mN = -1;

  protected Q nextQ(final int n) {
    return mSeries.coeff(2L * (n + 1)).abs();
  }

  @Override
  public Z next() {
    return nextQ(++mN).num();
  }
}
