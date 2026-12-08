package irvine.oeis.a135;

import irvine.factor.prime.Fast;
import irvine.factor.prime.PrimeCountSieve;
import irvine.math.function.Functions;

/**
 * Counting and indexed access for the prime/composite binary tree.
 * @author Gregory Morse
 */
public final class PrimeCompositeRanks {

  private PrimeCompositeRanks() { }

  /**
   * Count primes up to an inclusive bound.
   * @param n bound
   * @return count
   */
  public static long primeCount(final long n) {
    return n <= (1 << 20) ? Functions.PRIME_PI.l(n) : PrimeCountSieve.count(n);
  }

  /**
   * Select the given one-based prime.
   * @param ordinal prime index
   * @return prime
   */
  public static long prime(final long ordinal) {
    if (ordinal <= 1 << 17) {
      return Functions.PRIME.l(ordinal);
    }
    long low = ordinal;
    long high = Math.multiplyExact(2, ordinal);
    while (primeCount(high) < ordinal) {
      high = Math.multiplyExact(2, high);
    }
    while (low < high) {
      final long mid = low + (high - low) / 2;
      final long count = primeCount(mid);
      final long delta = ordinal - count;
      if (Math.abs(delta) <= 128) {
        final Fast prime = new Fast();
        long p = prime.prevPrime(mid + 1);
        for (long j = 0; j < Math.abs(delta); ++j) {
          p = delta > 0 ? prime.nextPrime(p) : prime.prevPrime(p);
        }
        return p;
      }
      if (delta <= 0) {
        high = mid;
      } else {
        low = mid + 1;
      }
    }
    return low;
  }

  /**
   * Select the given one-based composite.
   * @param ordinal composite index
   * @return composite
   */
  public static long composite(final long ordinal) {
    // Start below the answer and approach the first fixed point of
    // x -> ordinal + 1 + pi(x). That is exactly the first x with
    // x - 1 - pi(x) composites up to x numbering ordinal.
    long value = Math.addExact(ordinal, 1);
    while (true) {
      final long next = Math.addExact(Math.addExact(ordinal, 1), primeCount(value));
      if (next == value) {
        return value;
      }
      value = next;
    }
  }
}
