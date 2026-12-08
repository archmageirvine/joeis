package irvine.factor.util;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;

/**
 * Divisor counts and divisor sums for a fixed-size interval of positive integers.
 * @author Gregory Morse
 */
public class DivisorSumSieve {
  private final Fast mPrime = new Fast();
  private final long[] mRemaining;
  private final long[] mTau;
  private final long[] mSigma;

  /**
   * Construct the sieve.
   * @param length number of consecutive inputs
   */
  public DivisorSumSieve(final int length) {
    if (length <= 0) {
      throw new IllegalArgumentException("Positive interval length required");
    }
    mRemaining = new long[length];
    mTau = new long[length];
    mSigma = new long[length];
  }

  /**
   * Sieve an interval by removing all powers of the small primes.
   * @param start first input
   */
  public void sieve(final long start) {
    if (start <= 0) {
      throw new IllegalArgumentException("Positive interval start required");
    }
    final long end = Math.addExact(start, mRemaining.length - 1);
    for (int k = 0; k < mRemaining.length; ++k) {
      mRemaining[k] = start + k;
      mTau[k] = 1;
      mSigma[k] = 1;
    }
    final long root = Functions.SQRT.l(end);
    for (long p = 2; p <= root; p = mPrime.nextPrime(p)) {
      final long rem = start % p;
      for (long j = rem == 0 ? 0 : p - rem; j < mRemaining.length; j += p) {
        final int k = (int) j;
        long n = mRemaining[k];
        long power = 1;
        long count = 1;
        long sum = 1;
        do {
          n /= p;
          power *= p;
          sum = Math.addExact(sum, power);
          ++count;
        } while (n % p == 0);
        mRemaining[k] = n;
        mTau[k] *= count;
        mSigma[k] = Math.multiplyExact(mSigma[k], sum);
      }
    }
    for (int k = 0; k < mRemaining.length; ++k) {
      final long p = mRemaining[k];
      if (p > 1) {
        mTau[k] *= 2;
        mSigma[k] = Math.multiplyExact(mSigma[k], Math.addExact(p, 1));
      }
    }
  }

  /**
   * Return the divisor count.
   * @param index index in the current interval
   * @return the divisor count
   */
  public long tau(final int index) {
    return mTau[index];
  }

  /**
   * Return the divisor sum.
   * @param index index in the current interval
   * @return the divisor sum
   */
  public long sigma(final int index) {
    return mSigma[index];
  }
}
