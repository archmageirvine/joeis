package irvine.oeis.gf;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Reversion of t/U(t), with U(t) = t times a bilateral binomial series.
 * @author Gregory Morse
 */
public class BilateralReversionSequence extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Series<Z> mInverse;
  private int mN;

  /**
   * Construct the series.
   * @param a slope of the exterior exponent
   * @param b slope of the exponent of the inner monomial
   * @param c shift of the exponent of the inner monomial
   * @param d constant added to the inner monomial
   * @param e slope of the binomial exponent
   * @param f shift of the binomial exponent
   */
  protected BilateralReversionSequence(final int a, final int b, final int c, final long d, final int e, final int f) {
    mInverse = reversion(a, b, c, Z.valueOf(d), e, f);
  }

  /**
   * Return the inverse of t/U(t), where
   * U(t) = t * Sum_{k in Z} t^(a*k) (t^(b*k+c)+d)^(e*k+f).
   * The parameters are restricted to cases where the normalized bilateral sum has constant term one.
   * @param a slope of the exterior exponent
   * @param b slope of the exponent of the inner monomial
   * @param c shift of the exponent of the inner monomial
   * @param d constant added to the inner monomial
   * @param e slope of the binomial exponent
   * @param f shift of the binomial exponent
   * @return the inverted series
   */
  public static Series<Z> reversion(final int a, final int b, final int c, final Z d, final int e, final int f) {
    final Series<Z> unit = new Series<>() {
      @Override
      public Z coeff(final long n) {
        Z sum = Z.ZERO;
        if (n >= 1 && c == 0) {
          if (n == 1) {
            sum = d.add(1).pow(f);
          }
        } else if (n >= 1 && (n - 1) % c == 0 && (n - 1) / c <= f) {
          final long j = (n - 1) / c;
          sum = Binomial.binomial(f, j).multiply(d.pow(f - j));
        }
        for (long k = 1; k <= (n - 1) / a; ++k) {
          final long t = n - 1 - a * k;
          final long step = b * k + c;
          final long p = e * k + f;
          if (t % step == 0 && t / step <= p) {
            final long j = t / step;
            sum = sum.add(Binomial.binomial(p, j).multiply(d.pow(p - j)));
          }
        }
        // For k<0, factor out the negative monomial before expanding.
        for (long k = 1; ; ++k) {
          final long step = b * k - c;
          final long p = f - e * k;
          final long start = 1 - a * k - step * p;
          if (start > n) {
            return sum;
          }
          final long t = n - start;
          if (t % step == 0) {
            final long j = t / step;
            sum = sum.add(Binomial.binomial(p, j).multiply(d.pow(j)));
          }
        }
      }

      @Override
      public long bound() {
        return Long.MAX_VALUE;
      }
    };
    return RING.reversion(RING.shift(RING.inverse(unit), 1));
  }

  @Override
  public Z next() {
    return mInverse.coeff(++mN);
  }
}
