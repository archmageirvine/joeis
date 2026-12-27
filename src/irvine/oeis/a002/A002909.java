package irvine.oeis.a002;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A002909 Low temperature energy function for square lattice.
 * @author Sean A. Irvine
 */
public class A002909 extends Sequence0 {

  protected static final SeriesRing<Q> RING = SeriesRing.SQ;
  private int mN = -1;
  private final Series<Q> mLogDerivative;

  {
    // The energy series is 2 - 4x F'(x)/F(x), with F from A002890.
    final Series<Q> f = Series.create(new A002890());
    mLogDerivative = RING.divide(RING.diff(f), f);
  }

  @Override
  public Z next() {
    return ++mN == 0 ? Z.TWO : mLogDerivative.coeff(mN - 1).multiply(-4).toZ();
  }
}
