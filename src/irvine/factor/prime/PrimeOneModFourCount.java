package irvine.factor.prime;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts primes congruent to 1 modulo 4 using an incrementally extended sieve.
 * @author Gregory Morse
 */
public final class PrimeOneModFourCount {

  /** Largest bound retained in the packed sieve. */
  public static final long SIEVE_LIMIT = 1L << 30;

  private final Fast mPrimes = new Fast();
  private long mLimit = 1;
  // Only entries indexed by (n-1)/4 have a bit. The integer 1 is not prime.
  private long[] mComposite = {1};
  private int[] mPrefix = {0, 63};

  private void ensure(final long n) {
    if (n > mLimit) {
      long end = mLimit;
      while (n > end) {
        end <<= 1;
      }
      final int words = (int) ((end + 255) >>> 8);
      mComposite = Arrays.copyOf(mComposite, words);
      for (long p = 3; p * p <= end; p = mPrimes.nextPrime(p)) {
        final long step = 4 * p;
        long start = p * p;
        if (start <= mLimit) {
          start += ((mLimit - start) / step + 1) * step;
        }
        for (long q = start; q <= end; q += step) {
          final int bit = (int) ((q - 1) >>> 2);
          mComposite[bit >>> 6] |= 1L << (bit & 63);
        }
      }
      mLimit = end;
      mPrefix = new int[words + 1];
      for (int k = 0; k < words; ++k) {
        mPrefix[k + 1] = mPrefix[k] + Long.bitCount(~mComposite[k]);
      }
    }
  }

  /**
   * Count primes congruent to 1 modulo 4 at or below a sieved bound.
   * @param n inclusive bound, not exceeding the sieve limit
   * @return count
   */
  public int count(final long n) {
    if (n < 5) {
      return 0;
    }
    if (n > SIEVE_LIMIT) {
      throw new IllegalArgumentException();
    }
    ensure(n);
    final int bit = (int) ((n - 1) >>> 2);
    final int word = bit >>> 6;
    return mPrefix[word] + Long.bitCount(~mComposite[word] & (-1L >>> (63 - (bit & 63))));
  }

  /**
   * Count primes congruent to 1 modulo 4 at or below an arbitrary bound.
   * @param n inclusive bound
   * @return count
   */
  public Z count(final Z n) {
    if (n.compareTo(Z.valueOf(SIEVE_LIMIT)) <= 0) {
      return n.signum() <= 0 ? Z.ZERO : Z.valueOf(count(n.longValueExact()));
    }
    Z result = Z.valueOf(count(SIEVE_LIMIT));
    for (Z p = mPrimes.nextPrime(Z.valueOf(SIEVE_LIMIT)); p.compareTo(n) <= 0; p = mPrimes.nextPrime(p)) {
      if (p.mod(4) == 1) {
        result = result.add(1);
      }
    }
    return result;
  }
}
