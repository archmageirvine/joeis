package irvine.factor.prime;

import java.util.function.LongUnaryOperator;

import irvine.math.z.Z;

/**
 * Count integers with a prescribed number of prime factors counted with multiplicity.
 * @author Gregory Morse
 */
public final class AlmostPrimeCount {

  private AlmostPrimeCount() { }

  private static long count(final long x, final int k, final long start, final long product, final LongUnaryOperator pi) {
    long sum = 0;
    final long bound = x / product;
    for (long i = start; ; ++i) {
      final long p = Puma.prime(i);
      long q = bound;
      for (int j = 1; j < k; ++j) {
        q /= p;
        if (q < p) {
          return sum;
        }
      }
      sum += k == 2 ? pi.applyAsLong(product * p) - i + 1 : count(x, k - 1, i, product * p, pi);
    }
  }

  private static Z count(final Z limit, final int k, final long start) {
    if (k == 1) {
      return Z.valueOf(Math.max(0, PrimeCountSieve.count(limit.longValueExact()) - start + 1));
    }
    // Choose factors in nondecreasing order; the least is at most the k-th root.
    final Z max = limit.root(k);
    Z sum = Z.ZERO;
    for (long i = start; ; ++i) {
      final long p = Puma.prime(i);
      if (max.compareTo(p) < 0) {
        return sum;
      }
      sum = sum.add(count(limit.divide(p), k - 1, i));
    }
  }

  /**
   * Count k-almost primes up to and including the given limit.
   * @param limit upper bound
   * @param k number of prime factors
   * @return count
   */
  public static Z count(final Z limit, final int k) {
    if (limit.signum() <= 0 || k < 0) {
      return Z.ZERO;
    }
    if (k >= limit.bitLength()) {
      return Z.ZERO;
    }
    // For moderate bounds share a quotient sieve across all the choices
    // of k - 1 factors. Cap the two long arrays at 128 MiB combined.
    if (k > 1 && k <= 31 && limit.bitLength() <= 46) {
      final long x = limit.longValueExact();
      return Z.valueOf(count(x, k, 1, 1, PrimeCountSieve.quotients(x, 1 << (k - 1))));
    }
    return k == 0 ? Z.ONE : count(limit, k, 1);
  }
}
