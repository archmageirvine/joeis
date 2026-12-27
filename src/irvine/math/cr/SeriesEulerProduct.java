package irvine.math.cr;

import java.util.function.IntFunction;

import irvine.factor.prime.Fast;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Euler products of series with bounded coefficients at reciprocal primes.
 * @author Gregory Morse
 */
public final class SeriesEulerProduct {

  private SeriesEulerProduct() { }

  /**
   * Compute the product of F(1/p) over all primes, where
   * <code>F(x) = 1 + sum_{k&gt;=2} a(k) x^k</code> and
   * <code>|a(k)| &lt;= k-1</code>.
   * @param coefficient coefficients of F from index 2
   * @return the product
   */
  public static CR product(final IntFunction<Q> coefficient) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int m = Math.max(0, -precision) + 32 + Z.valueOf(Math.max(1, -precision)).bitLength();
        final int r = (m + 6) / 7;
        final int bits = m + 2 * r;
        final Z unit = Z.ONE.shiftLeft(bits);
        final Z[] a = new Z[m + 1];
        for (int k = 2; k <= m; ++k) {
          final Q q = coefficient.apply(k);
          if (q.abs().compareTo(new Q(k - 1)) > 0) {
            throw new IllegalArgumentException("Coefficient exceeds bound at " + k);
          }
          a[k] = q.num().shiftLeft(bits).divide(q.den());
        }
        // Small primes: evaluate directly. The discarded tail is at most
        // (m+1)/2^m and all partial products are bounded by exp(zeta(2)).
        final Fast primes = new Fast();
        Z prefix = unit;
        for (long p = 2; p < 256; p = primes.nextPrime(p)) {
          Z t = Z.ZERO;
          for (int k = m; k >= 2; --k) {
            t = t.add(a[k]).divide(p);
          }
          prefix = prefix.multiply(unit.add(t.divide(p))).shiftRight(bits);
        }
        // Compute d(k) = [x^k] x F'(x)/F(x). Since sum (k-1)/2^k = 1,
        // induction gives |d(k)| <= k*2^k. For p > 256 the sum of p^(-k)
        // is at most 256^(1-k)/(k-1), so the log tail decays as 2^(-7r).
        final Z[] d = new Z[r + 1];
        for (int k = 2; k <= r; ++k) {
          Z t = Z.ZERO;
          for (int j = 2; j <= k - 2; ++j) {
            t = t.add(a[j].multiply(d[k - j]));
          }
          d[k] = a[k].multiply(k).subtract(t.shiftRight(bits));
        }
        // Invert log zeta(k) = sum_{j>=1} P(j*k)/j, with the
        // small primes removed from both sides.
        final Z[] rest = new Z[r + 1];
        Z sum = Z.ZERO;
        for (int k = r; k >= 2; --k) {
          Z v = Zeta.zeta(k).getApprox(-bits);
          for (long p = 2; p < 256; p = primes.nextPrime(p)) {
            v = v.subtract(v.divide(Z.valueOf(p).pow(k)));
          }
          v = CR.valueOf(v).shiftRight(bits).log().getApprox(-bits);
          for (int j = 2; j * k <= r; ++j) {
            v = v.subtract(rest[j * k].divide(j));
          }
          rest[k] = v;
          sum = sum.add(d[k].multiply(v).divide(k).shiftRight(bits));
        }
        final CR result = CR.valueOf(sum).shiftRight(bits).exp().multiply(prefix).shiftRight(bits);
        return result.getApprox(precision - 8).add(128).shiftRight(8);
      }
    };
  }
}
