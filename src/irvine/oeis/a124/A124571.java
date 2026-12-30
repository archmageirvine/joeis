package irvine.oeis.a124;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A124571 Expansion of limit b(n)/x^n where b(n) = b(n-1)^2 + b(n-1)*x, b(1) = x^2.
 * @author Sean A. Irvine
 */
public class A124571 extends Sequence1 {

  private static final SeriesRing<Z> SZ = SeriesRing.SZ;
  private Series<Z> mS = SZ.x();
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    mS = SZ.multiply(mS, SZ.add(SZ.one(), SZ.shift(mS, mN - 1)));
    return mS.coeff(mN);
  }
}

