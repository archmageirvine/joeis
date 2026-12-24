package irvine.oeis.a391;

import irvine.factor.prime.Fast;
import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A391785 Decimal expansion of zeta(2) * Product_{p prime} (1 - 2/p^2 + 1/p^(5/2) - 1/p^(7/2) + 1/p^4).
 * @author Gregory Morse
 */
public class A391785 extends DecimalExpansionSequence {

  private static final int[] POLY = {1, 0, 0, 0, -2, 1, 0, -1, 1};
  private static final int CUTOFF = 64;

  // Euler's transformation of eta(n/2). Its m-th difference is between 0 and 1,
  // so dropping all terms after m differences costs at most 2^-m.
  private static CR zeta(final int n) {
    if ((n & 1) == 0) {
      return Zeta.zeta(n / 2);
    }
    final CR eta = new CR() {
      @Override
      protected Z approximate(final int precision) {
        if (precision >= 0) {
          return Z.ZERO;
        }
        final int m = 4 - precision;
        final int guard = 35 - Integer.numberOfLeadingZeros(m);
        final Z unit = Z.ONE.shiftLeft(2 * (guard - precision));
        Z weight = Z.ONE.shiftLeft(m);
        Z bin = Z.ONE;
        Z sum = Z.ZERO;
        for (int k = 0; k < m; ++k) {
          weight = weight.subtract(bin);
          final Z term = unit.divide(Z.valueOf(k + 1).pow(n)).sqrt().multiply(weight);
          sum = sum.add((k & 1) == 0 ? term : term.negate());
          bin = bin.multiply(m - k).divide(k + 1);
        }
        return scale(sum, -m - guard);
      }
    };
    return eta.divide(CR.ONE.subtract(CR.TWO.sqrt().shiftRight(n / 2)));
  }

  private static CR product() {
    final Fast primes = new Fast();
    CR prefix = Zeta.zeta(2);
    for (long p = 2; p < CUTOFF; p = primes.nextPrime(p)) {
      final CR x = CR.valueOf(p).sqrt().inverse();
      CR f = CR.ZERO;
      for (int i = POLY.length - 1; i >= 0; --i) {
        f = f.multiply(x).add(POLY[i]);
      }
      prefix = prefix.multiply(f);
    }
    final CR log = new CR() {
      @Override
      protected Z approximate(final int precision) {
        // Factor P(x) = product (1-x^n)^(-e[n]) via its logarithmic derivative.
        // P has no zeros for |x| <= 1/2, so |e[n]| <= 8*2^n.
        // For n >= 4 the remaining log zeta is bounded by 130*8^-n.
        final int limit = Math.max(4, (16 - precision) / 2);
        final int guard = 35 - Integer.numberOfLeadingZeros(limit);
        final Z[] d = new Z[limit + 1];
        final Z[] e = new Z[limit + 1];
        Z sum = Z.ZERO;
        for (int n = 1; n <= limit; ++n) {
          Z t = n < POLY.length ? Z.valueOf(n * POLY[n]) : Z.ZERO;
          for (int k = 1; k < n && k < POLY.length; ++k) {
            t = t.subtract(d[n - k].multiply(POLY[k]));
          }
          d[n] = t;
          for (int k = 4; k <= n / 2; ++k) {
            if (n % k == 0) {
              t = t.subtract(e[k].multiply(k));
            }
          }
          e[n] = t.divide(n);
          if (!e[n].isZero()) {
            CR z = zeta(n);
            for (long p = 2; p < CUTOFF; p = primes.nextPrime(p)) {
              z = z.multiply(CR.ONE.subtract(CR.valueOf(Z.valueOf(p).pow(n)).sqrt().inverse()));
            }
            sum = sum.add(z.log().multiply(e[n]).getApprox(precision - guard));
          }
        }
        return scale(sum, -guard);
      }
    };
    return prefix.multiply(log.exp());
  }

  /** Construct the sequence. */
  public A391785() {
    super(0, product());
  }
}
