package irvine.math.cr;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Euler products of rational functions evaluated at reciprocal primes.
 * @author Gregory Morse
 */
public final class RationalEulerProduct {

  private RationalEulerProduct() { }

  private static int bound(final int[] a) {
    if (a.length == 0 || a[0] != 1) {
      throw new IllegalArgumentException("Expected constant term 1");
    }
    int b = 1;
    for (int k = 1; k < a.length; ++k) {
      b = Math.max(b, Math.toIntExact(1 + Math.abs((long) a[k])));
    }
    return b;
  }

  private static Q evaluate(final int[] a, final long p) {
    Q v = Q.ZERO;
    for (int k = a.length - 1; k >= 0; --k) {
      v = v.divide(p).add(a[k]);
    }
    return v;
  }

  // Coefficients of x A'(x) / A(x).
  private static Z derivative(final int[] a, final Z[] d, final int n) {
    Z v = n < a.length ? Z.valueOf(a[n]).multiply(n) : Z.ZERO;
    for (int k = 1; k < n && k < a.length; ++k) {
      v = v.subtract(d[n - k].multiply(a[k]));
    }
    d[n] = v;
    return v;
  }

  /**
   * Compute the product of A(1/p)/B(1/p) over primes p at least start.
   * Both polynomials must have constant term 1 and equal linear terms.
   * @param start first prime lower bound
   * @param numerator coefficients of A in ascending order
   * @param denominator coefficients of B in ascending order
   * @return the product
   */
  public static CR product(final long start, final int[] numerator, final int[] denominator) {
    final int[] a = numerator.clone();
    final int[] b = denominator.clone();
    // Cauchy bound for the reciprocal roots of both polynomials.
    final long cutoff = 4L * Math.max(bound(a), bound(b));
    if (start < 2 || (a.length > 1 ? a[1] : 0) != (b.length > 1 ? b[1] : 0)) {
      throw new IllegalArgumentException();
    }
    final Fast primes = new Fast();
    final List<Long> removed = new ArrayList<>();
    Q prefix = Q.ONE;
    for (long p = 2; p < Math.max(start, cutoff); p = primes.nextPrime(p)) {
      removed.add(p);
      if (p >= start) {
        prefix = prefix.multiply(evaluate(a, p)).divide(evaluate(b, p));
      }
    }
    if (prefix.isZero()) {
      return CR.ZERO;
    }
    final CR log = new CR() {
      @Override
      protected Z approximate(final int precision) {
        // Write A/B = product (1-x^n)^(-e_n). By Mobius inversion,
        // |e_n| <= (deg A + deg B) (cutoff/4)^n. The log of the
        // remaining zeta factor is at most 2(1+cutoff)/cutoff^n.
        final int guard = 4 + Z.valueOf(cutoff + 1).multiply(a.length + b.length).bitLength();
        final int limit = Math.max(2, (guard - precision + 1) / 2);
        final int extra = 35 - Integer.numberOfLeadingZeros(limit);
        final Z[] u = new Z[limit + 1];
        final Z[] v = new Z[limit + 1];
        final Z[] e = new Z[limit + 1];
        Z sum = Z.ZERO;
        for (int n = 1; n <= limit; ++n) {
          Z t = derivative(a, u, n).subtract(derivative(b, v, n));
          for (int d = 2; d <= n / 2; ++d) {
            if (n % d == 0) {
              t = t.subtract(e[d].multiply(d));
            }
          }
          e[n] = t.divide(n);
          if (!e[n].isZero()) {
            Q correction = Q.ONE;
            for (final long p : removed) {
              final Z power = Z.valueOf(p).pow(n);
              correction = correction.multiply(power.subtract(1)).divide(power);
            }
            final CR term = Zeta.acceleratedZeta(n).multiply(correction).log().multiply(e[n]);
            sum = sum.add(term.getApprox(precision - extra));
          }
        }
        return scale(sum, -extra);
      }
    };
    return log.exp().multiply(prefix);
  }
}
