package irvine.math.cr;

import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;

/**
 * Prime sums weighted by logarithms.
 * @author Gregory Morse
 */
public final class LogPrimeSum {

  private LogPrimeSum() { }

  /**
   * Sum log(p) F(1/p) over primes p, where F has vanishing constant and
   * linear terms and the remaining coefficients are in {-1, 0, 1}.
   * @param coefficient coefficients of F from index 2
   * @return the sum
   */
  public static CR sum(final IntUnaryOperator coefficient) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int bits = Math.max(0, -precision);
        final int n = bits + 32 + 4 * Z.valueOf(bits + 64).bitLength();
        final Z unit = Z.ONE.shiftLeft(n);
        final Z[] w = new Z[n + 1];
        final Z[] v = new Z[n + 1];
        // Euler transform of eta and its negative derivative. The
        // truncation error at s >= 2 is at most 2^-n for each series:
        // in the Gamma(s,1) integral the difference factor (1-exp(-t))^n
        // is bounded by 1, and Var(log t) = trigamma(s) < 1.
        Z binomial = Z.ONE;
        Z tail = unit;
        for (int k = 1; k <= n; ++k) {
          tail = tail.subtract(binomial);
          w[k] = (k & 1) == 1 ? tail : tail.negate();
          v[k] = w[k].multiply(CR.valueOf(k).log().getApprox(-n)).shiftRight(n);
          binomial = binomial.multiply(n - k + 1).divide(k);
        }
        final Z log2 = CR.TWO.log().getApprox(-n);
        final Z[] values = new Z[n + 1];
        int active = n;
        for (int s = 1; s <= n; ++s) {
          Z eta = Z.ZERO;
          Z derivative = Z.ZERO;
          for (int k = 1; k <= active; ++k) {
            w[k] = w[k].divide(k);
            v[k] = v[k].divide(k);
            eta = eta.add(w[k]);
            derivative = derivative.add(v[k]);
          }
          while (active > 1 && w[active].isZero() && v[active].isZero()) {
            --active;
          }
          if (s >= 2) {
            // -zeta'/zeta = -eta'/eta + log(2)/(2^(s-1)-1).
            values[s] = derivative.shiftLeft(n).divide(eta).add(log2.divide(Z.ONE.shiftLeft(s - 1).subtract(1)));
          }
        }
        // Remove the higher prime powers in descending order.
        Z total = Z.ZERO;
        for (int s = n; s >= 2; --s) {
          for (int j = 2 * s; j <= n; j += s) {
            values[s] = values[s].subtract(values[j]);
          }
          total = total.add(values[s].multiply(coefficient.applyAsInt(s)));
        }
        return total.shiftRight(n + precision - 1).add(1).shiftRight(1);
      }
    };
  }
}
