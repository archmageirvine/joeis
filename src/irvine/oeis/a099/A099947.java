package irvine.oeis.a099;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000110;

/**
 * A099947 Number of topologically connected set partitions of {1,...,n}.
 * @author Gregory Morse
 */
public class A099947 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Series<Z> mBell = Series.toZ(Series.create(new A000110()));
  private final Series<Z> mA = RING.inverse(RING.shift(RING.reversion(RING.shift(mBell, 1)), -1));
  private int mN = -1;

  @Override
  public Z next() {
    return mA.coeff(++mN);
  }
}
