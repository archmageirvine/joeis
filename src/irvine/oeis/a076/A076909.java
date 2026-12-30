package irvine.oeis.a076;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A076909 Coefficients of 4-point function in dimension 4.
 * @author Gregory Morse
 */
public class A076909 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final Series<Q> mSeries;
  private final int mPower;
  private int mN = -1;

  // Coefficients of h^j for j = 0, 1, 2 in the hypergeometric period
  // with factors (i + d*h) in the numerator and (i + h)^d below.
  private static Series<Q> period(final int d, final int j) {
    return RING.cache(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        final Z a = Functions.FACTORIAL.z(d * n).divide(Functions.FACTORIAL.z(n).pow(d));
        if (j == 0) {
          return new Q(a);
        }
        Q b = Q.ZERO;
        Q c = Q.ZERO;
        for (long i = 1; i <= d * n; ++i) {
          if (i > n) {
            b = b.add(new Q(d, i));
          }
          if (j == 2) {
            c = c.subtract(new Q((long) d * d - (i <= n ? d : 0), Z.valueOf(i).square()));
          }
        }
        return j == 1 ? b.multiply(a) : b.square().add(c).multiply(a).divide(2);
      }
    });
  }

  private static Series<Q> theta(final Series<Q> f) {
    return RING.shift(RING.diff(f), 1);
  }

  // Morrison, arXiv:alg-geom/9609021, Tables 1, 3-5. A zero index
  // selects the full n-point function; otherwise compute Y^a_b.
  protected A076909(final int n, final int a, final int b) {
    final int d = n + 2;
    final Series<Q> f = period(d, 0);
    final Series<Q> log = RING.cache(RING.divide(period(d, 1), f));
    final Series<Q> jac = RING.cache(RING.add(RING.one(), theta(log)));
    final Series<Q> disc = RING.create(Q.ONE, new Q(Z.valueOf(d).pow(d).negate()));
    final Series<Q> full = RING.divide(RING.one(), RING.multiply(disc, RING.multiply(RING.pow(f, 2), RING.pow(jac, n))));
    final Series<Q> y;
    if (a == 0) {
      y = full;
    } else {
      final Series<Q> correction = RING.subtract(RING.divide(period(d, 2), f), RING.divide(RING.pow(log, 2), Q.TWO));
      final Series<Q> first = RING.divide(theta(correction), jac);
      final Series<Q> y11 = RING.cache(RING.add(RING.one(), RING.divide(theta(first), jac)));
      if (b == 1) {
        y = y11;
      } else {
        // After division by d, the full coupling is Y11^2 Y12^(n-4)
        // in dimensions 5 and 6, and Y22 = Y12^2 / Y11 in dimension 6.
        final Series<Q> ratio = RING.divide(full, RING.pow(y11, 2));
        y = a == 2 ? RING.divide(ratio, y11) : n == 5 ? ratio : RING.sqrt(ratio);
      }
    }
    final Series<Q> q = RING.shift(RationalSeriesEnum.EXP.s(log), 1);
    mSeries = RING.cache(RING.multiply(RING.substitute(y, RING.reversion(q)), new Q(d)));
    mPower = a == 0 ? -1 : 4 - a - b;
  }

  /** Construct the sequence. */
  public A076909() {
    this(4, 0, 0);
  }

  @Override
  public Z next() {
    if (++mN == 0 || mPower < 0) {
      return mSeries.coeff(mN).toZ();
    }
    // Remove the multiple covers and the degree weight.
    return Integers.SINGLETON.sumdiv(mN, k -> mSeries.coeff(k).toZ().multiply(Functions.MOBIUS.i(mN / k)))
      .divide(Z.valueOf(mN).pow(mPower));
  }
}
