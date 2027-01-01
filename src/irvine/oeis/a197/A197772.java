package irvine.oeis.a197;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A197772 G.f.: A(x) = 1/(1 - x*B(x)), where B(x) = 1/(1 - x*C(x)^2); C(x) = 1/(1 - x*D(x)^3); D(x) = 1/(1 - x*E(x)^4); ...
 * @author Gregory Morse
 */
public class A197772 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private int mN = -1;

  @Override
  public Z next() {
    Series<Z> f = RING.one();
    for (int k = ++mN; k >= 1; --k) {
      f = RING.inverse(RING.subtract(RING.one(), RING.shift(RING.pow(f, k), 1)));
    }
    return f.coeff(mN);
  }
}
