package irvine.oeis.a045;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A045515 Number of conjugacy classes of elements of order n in 2.E_7(C).
 * @author Sean A. Irvine
 */
public class A045515 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Series<Z> mGf;
  private int mN = -1;

  {
    // The constant component modulo z^2-1 is the average at z = +/-1.
    Series<Z> den = RING.multiply(RING.oneMinusXToTheN(2), RING.oneMinusXToTheN(4));
    for (int k = 1; k <= 3; ++k) {
      den = RING.multiply(den, RING.oneMinusXToTheN(k));
    }
    Series<Z> plus = den;
    Series<Z> minus = den;
    for (int k = 1; k <= 3; ++k) {
      plus = RING.multiply(plus, RING.oneMinusXToTheN(k));
      minus = RING.multiply(minus, RING.onePlusXToTheN(k));
    }
    mGf = RING.add(RING.inverse(plus), RING.inverse(minus));
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (final Z dd : Jaguar.factor(mN).divisors()) {
      final int d = dd.intValue();
      sum = sum.add(mGf.coeff(d).divide2().multiply(Functions.MOBIUS.i(mN / d)));
    }
    return sum;
  }
}
