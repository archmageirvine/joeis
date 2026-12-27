package irvine.oeis.a076;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A076491 a(2*n), a(2*n+1) is the smallest consecutive prime pairs with at least n distinct common decimal digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A076491 extends FiniteSequence {

  private static long first(final Fast primes, final int n, final int left, final long k, final int used) {
    final int digits = Integer.bitCount(used);
    if (digits + left < n) {
      return -1;
    }
    if (left == 0) {
      if (primes == null || primes.isPrime(k)) {
        long other = primes == null ? k + 1 : primes.nextPrime(k);
        int mask = 0;
        while (other != 0) {
          mask |= 1 << (other % 10);
          other /= 10;
        }
        final int common = Integer.bitCount(mask & used);
        if (primes == null ? common == n : common >= n) {
          return k;
        }
      }
      return -1;
    }
    for (int d = k == 0 ? 1 : 0; d < 10; ++d) {
      final long t = first(primes, n, left - 1, 10 * k + d, used | (1 << d));
      if (t >= 0) {
        return t;
      }
    }
    return -1;
  }

  protected A076491(final boolean primePairs) {
    super(0, FINITE, new Z[0]);
    final Fast primes = primePairs ? new Fast() : null;
    if (!primePairs) {
      add(Z.ZERO);
    }
    for (int n = primePairs ? 0 : 1; n <= 10; ++n) {
      // A ten-digit prime cannot contain every digit (digit sum 45).
      int len = primePairs && n == 10 ? 11 : Math.max(1, n);
      long k;
      while ((k = first(primes, n, len++, 0, 0)) < 0) {
        // Try the next length.
      }
      add(Z.valueOf(k));
      if (primePairs) {
        add(Z.valueOf(primes.nextPrime(k)));
      }
    }
  }

  /** Construct the sequence. */
  public A076491() {
    this(true);
  }
}
