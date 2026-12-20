package irvine.oeis.a000;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A000998 From a differential equation.
 * @author Sean A. Irvine
 */
public class A000998 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final List<Series<Q>> mProducts = new ArrayList<>();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN % 3 == 0) {
      final int k = mProducts.size();
      final Series<Q> prev = k == 0 ? SQ.one() : mProducts.get(k - 1);
      mProducts.add(SQ.divide(prev, SQ.pow(SQ.oneMinusXToTheN(new Q(k + 1), 1), 3)));
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < mProducts.size(); ++k) {
      sum = sum.add(mProducts.get(k).coeff(mN - 3L * k).toZ());
    }
    return sum;
  }
}
