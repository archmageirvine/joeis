package irvine.oeis.a059;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A059715 Number of multi-directed animals on the triangular lattice.
 * @author Sean A. Irvine
 */
public class A059715 extends Sequence1 {

  // After Jean-Fran&ccedil;ois Alcover

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Series<Z>> mP = new ArrayList<>();
  private final List<Series<Z>> mC = new ArrayList<>();
  private Series<Z> mPrev = RING.one();
  private Series<Z> mF = RING.one();
  private Series<Z> mSum = RING.zero();
  private int mN = 0;

  private void step() {
    final int n = mP.size();
    if (n >= 2) {
      final Series<Z> f = RING.subtract(mF, RING.multiply(RING.x(), mPrev));
      mPrev = mF;
      mF = f;
    }
    Series<Z> c = RING.inverse(mF);
    mP.add(c);
    // In the auxiliary variable t, C(t) = P(t)/(1+t P(t)).
    for (int k = 0; k < n; ++k) {
      c = RING.subtract(c, RING.multiply(mC.get(k), mP.get(n - k - 1)));
    }
    mC.add(c);
    mSum = RING.add(mSum, c);
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    while (mP.size() <= 2 * mN) {
      step();
    }
    return RING.inverse(mSum).coeff(mN).negate();
  }
}
