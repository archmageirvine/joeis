package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Sum of log(p)/p^(ks) over primes p and positive k, optionally restricted to k = 1.
 * @author Gregory Morse
 */
public final class PrimeLogSum extends CR {

  private final int mS;
  private final boolean mPrimesOnly;

  /**
   * Construct the prime sum.
   * @param s integer exponent greater than 1
   * @param primesOnly restrict the sum to primes rather than all prime powers
   */
  public PrimeLogSum(final int s, final boolean primesOnly) {
    if (s < 2) {
      throw new IllegalArgumentException();
    }
    mS = s;
    mPrimesOnly = primesOnly;
  }

  @Override
  protected Z approximate(final int precision) {
    // The full sum is -zeta'(s)/zeta(s). Mobius inversion restricts it to primes.
    // Euler-transform eta and eta' together. The weight of j is
    // (-1)^(j-1) * Sum_{i=j..n} binomial(n,i)/2^n.
    final int bits = Math.max(8, -precision);
    final int n = bits + 16 + 3 * Integer.SIZE - 3 * Integer.numberOfLeadingZeros(bits);
    final Z scale = Z.ONE.shiftLeft(n);
    final Z[] weights = new Z[n + 1];
    final Z[] logs = new Z[n + 1];
    Z w = scale;
    Z binom = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      w = w.subtract(binom);
      weights[j] = (j & 1) == 1 ? w : w.negate();
      binom = binom.multiply(n - j + 1).divide(j);
      logs[j] = CR.valueOf(j).log().getApprox(-n);
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= (mPrimesOnly ? n / mS : 1); ++k) {
      final int mu = mPrimesOnly ? Functions.MOBIUS.i(k) : 1;
      if (mu != 0) {
        final int m = mS * k;
        Z eta = Z.ZERO;
        Z negDerivative = Z.ZERO;
        for (int j = 1; j <= n; ++j) {
          final Z term = weights[j].divide(Z.valueOf(j).pow(m));
          if (term.isZero()) {
            break;
          }
          eta = eta.add(term);
          negDerivative = negDerivative.add(logs[j].multiply(term));
        }
        // eta(m) = (1 - 2^(1-m)) * zeta(m).
        final Z correction = logs[2].divide(Z.ONE.shiftLeft(m - 1).subtract(1));
        sum = sum.add(negDerivative.divide(eta).add(correction).multiply(mu));
      }
    }
    return sum.add(Z.ONE.shiftLeft(n + precision - 1)).shiftRight(n + precision);
  }
}
