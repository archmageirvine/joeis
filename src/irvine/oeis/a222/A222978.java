package irvine.oeis.a222;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A222978 Smallest member of sociable quadruples with signature: abundant, abundant, abundant, deficient.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A222978 extends LambdaSequence {

  private static final class Search {

    private static final int BLOCK = 1 << 16;
    private static final long LIMIT = 1L << 32;
    private final SegmentedMultiplicativeSieve mSieve = SegmentedMultiplicativeSieve.sigma(BLOCK);
    private final long[] mPrime = new long[1 << 14];
    private final long[] mInverse = new long[mPrime.length];
    private final long[] mLimit = new long[mPrime.length];
    private final long[] mComposite = new long[(int) (LIMIT / 192) + 1];
    private long mN = 0;

    // Numbers coprime to 6 come in pairs 6k+1, 6k+5 with ranks 2k and 2k+1.
    private boolean isPrime(final long n) {
      final int i = (int) (n / 3);
      return (mComposite[i >>> 6] & (1L << i)) == 0;
    }

    private void sieve() {
      for (long p = 5; p * p < LIMIT; p += 2) {
        if (p % 3 != 0 && isPrime(p)) {
          for (long r = p * p; r < LIMIT; r += 6 * p) {
            final int i = (int) (r / 3);
            mComposite[i >>> 6] |= 1L << i;
          }
          for (long r = p * (p + (p % 6 == 1 ? 4 : 2)); r < LIMIT; r += 6 * p) {
            final int i = (int) (r / 3);
            mComposite[i >>> 6] |= 1L << i;
          }
        }
      }
    }

    private Search() {
      sieve();
      final Fast primes = new Fast();
      long p = 2;
      for (int k = 0; k < mPrime.length; ++k) {
        p = primes.nextPrime(p);
        mPrime[k] = p;
        // Newton iteration for the inverse of an odd prime modulo 2^64.
        long inv = p;
        for (int j = 0; j < 5; ++j) {
          inv *= 2 - p * inv;
        }
        mInverse[k] = inv;
        mLimit[k] = Long.divideUnsigned(-1L, p);
      }
    }

    // Subsequent members of the cycle need not be in the sieved interval.
    private long aliquot(final long n, final boolean abundant) {
      final int twos = Long.numberOfTrailingZeros(n);
      long r = n >> twos;
      long sigma = Long.MAX_VALUE >>> (62 - twos);
      if (!abundant && (n + mN) % sigma != 0) {
        return 0;
      }
      for (int k = 0; k < mPrime.length; ++k) {
        final long p = mPrime[k];
        // At p=43 and r<43^7 at most six remaining prime factors
        // give sigma(r)/r < (43/42)^6 < 43/37.
        if (k == 12 && abundant && r < 271818611107L && n < 1000000000000L && sigma * r * 43 <= 74 * n) {
          return 0;
        }
        if (p * p > r || k == 12 && r < LIMIT && isPrime(r)) {
          return (r == 1 ? sigma : Math.multiplyExact(sigma, r + 1)) - n;
        }
        // Multiplication wraps modulo 2^64. The putative quotient fits in
        // [0, (2^64-1)/p] precisely when the division was exact.
        long q = r * mInverse[k];
        if (Long.compareUnsigned(q, mLimit[k]) <= 0) {
          long sum = 1;
          do {
            r = q;
            sum = Math.addExact(Math.multiplyExact(sum, p), 1);
            q = r * mInverse[k];
          } while (Long.compareUnsigned(q, mLimit[k]) <= 0);
          sigma = Math.multiplyExact(sigma, sum);
          if (k >= 12 && r > 1 && r < LIMIT && isPrime(r)) {
            return Math.multiplyExact(sigma, r + 1) - n;
          }
          if (!abundant && (n + mN) % sigma != 0) {
            return 0;
          }
        }
      }
      return Math.multiplyExact(sigma, Functions.SIGMA1.l(r)) - n;
    }

    private boolean matches(final long b) {
      final long c = aliquot(b, true);
      if (c <= b) {
        return false;
      }
      // If c > 2a then d > c must be odd, so even c must be a
      // square or twice a square (otherwise sigma(c) is even).
      if ((c & 1) == 0 && c / 2 > mN) {
        final long odd = c >> Long.numberOfTrailingZeros(c);
        final long root = (long) Math.sqrt(odd);
        if (root * root != odd) {
          return false;
        }
      }
      final long d = aliquot(c, true);
      // If d is even then d/2 is already a proper divisor of d.
      return d > c && ((d & 1) != 0 || d / 2 <= mN) && aliquot(d, false) == mN;
    }

    private Z find(final long index) {
      final TreeSet<Long> hits = new TreeSet<>();
      long lower = 1;
      long upper = 6L << 30;
      long n = index;
      while (true) {
        // Sieve only odd u: sigma(2^k u) = (2^(k+1)-1) sigma(u).
        for (long start = 1; start <= upper; start += 2 * BLOCK) {
          mSieve.sieve(start, 2);
          for (int j = 0; j < BLOCK; ++j) {
            final long u = start + 2L * j;
            final long sum = mSieve.value(j);
            for (mN = u; mN <= upper; mN *= 2) {
              if (mN >= lower) {
                final long b = (Long.MAX_VALUE >>> (62 - Long.numberOfTrailingZeros(mN))) * sum - mN;
                if (b > mN && matches(b)) {
                  hits.add(mN);
                  if (hits.size() >= n) {
                    upper = hits.last();
                  }
                }
              }
            }
          }
        }

        while (!hits.isEmpty()) {
          final long a = hits.pollFirst();
          if (--n == 0) {
            return Z.valueOf(a);
          }
        }
        lower = upper + 1;
        upper = Math.multiplyExact(upper, 2);
      }
    }
  }

  /**
   * Search without the cached terms.
   * @param n index
   * @return the least element of the n-th quadruple
   */
  public static Z compute(final long n) {
    if (n < 1 || n > 3) {
      throw new UnsupportedOperationException("no further terms known");
    }
    return new Search().find(n);
  }

  /** Construct the sequence. */
  public A222978() {
    // Even the first cycle requires sieving hundreds of millions of inputs.
    super(1, n -> {
      if (n == 1) {
        return Z.valueOf(330003580);
      } else if (n == 2) {
        return Z.valueOf(3705771825L);
      } else if (n == 3) {
        return Z.valueOf(5373457070L);
      }
      throw new UnsupportedOperationException("no further terms known");
    });
  }
}
