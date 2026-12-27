package irvine.factor.prime;

import java.util.function.LongUnaryOperator;

import irvine.math.function.Functions;

/**
 * Count primes by sieving the distinct integer quotients of the bound.
 * @author Gregory Morse
 */
public final class PrimeCountSieve {

  private PrimeCountSieve() {
  }

  /**
   * Count primes not exceeding the specified bound.
   * @param x inclusive bound
   * @return the number of primes not exceeding x
   */
  public static long count(final long x) {
    return x < 2 ? 0 : quotients(x, 1).applyAsLong(1);
  }

  // Return d -> pi(floor(x/d)) for d >= first. The almost-prime
  // counter needs only quotients by a product of k - 1 primes.
  static LongUnaryOperator quotients(final long x, final int first) {
    final int r = Math.toIntExact(Math.min(Functions.SQRT.l(x), x / first));
    final long[] small = new long[r + 1];
    final long[] large = new long[r + 1];
    for (int i = 1; i <= r; ++i) {
      small[i] = i - 1L;
      large[i] = x / i - 1;
    }
    for (int p = 2; p <= r; ++p) {
      final long preceding = small[p - 1];
      if (small[p] != preceding) {
        final long square = (long) p * p;
        final int limit = (int) Math.min(r, x / square);
        // Remove numbers whose least prime factor is p. Descending bounds
        // ensure the count up to floor(bound/p) is still from before this step.
        for (int i = first; i <= limit; ++i) {
          final long product = (long) i * p;
          large[i] -= (product <= r ? large[(int) product] : small[(int) (x / product)]) - preceding;
        }
        for (int v = r; v >= square; --v) {
          small[v] -= small[v / p] - preceding;
        }
      }
    }
    return d -> d <= r ? large[(int) d] : small[(int) (x / d)];
  }
}
