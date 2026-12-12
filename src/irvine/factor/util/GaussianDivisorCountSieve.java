package irvine.factor.util;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;

/**
 * Count Gaussian divisors of powers of rational integers on a segment.
 * @author Gregory Morse
 */
public final class GaussianDivisorCountSieve {

  private final Fast mPrime = new Fast();
  private final long[] mRemaining;
  private final long[] mCounts;
  private final int mPower;

  /**
   * Construct the sieve.
   * @param length number of inputs in a segment
   * @param power count divisors of each input raised to this power
   */
  public GaussianDivisorCountSieve(final int length, final int power) {
    mRemaining = new long[length];
    mCounts = new long[length];
    mPower = power;
  }

  private long localCount(final long p, final int e) {
    final long exponent = (long) e * mPower;
    if (p == 2) {
      return 2 * exponent + 1;
    }
    final long count = exponent + 1;
    return (p & 3) == 3 ? count : count * count;
  }

  /**
   * Sieve a segment of consecutive integers or consecutive odd integers.
   * @param start positive first input
   * @param step one for consecutive integers, two for consecutive odd integers
   */
  public void sieve(final long start, final int step) {
    if (start <= 0 || !(step == 1 || step == 2 && (start & 1) == 1)) {
      throw new IllegalArgumentException("Expected a positive interval or odd interval");
    }
    final long bound = Math.addExact(start, (long) step * (mRemaining.length - 1));
    for (int k = 0; k < mRemaining.length; ++k) {
      mRemaining[k] = start + (long) step * k;
      mCounts[k] = 1;
    }
    final long limit = Functions.SQRT.l(bound);
    for (long p = step == 1 ? 2 : 3; p <= limit; p = mPrime.nextPrime(p)) {
      final long remainder = start % p;
      long delta = remainder == 0 ? 0 : p - remainder;
      if (step == 2 && (delta & 1) == 1) {
        delta += p;
      }
      for (long j = delta / step; j < mRemaining.length; j += p) {
        final int k = (int) j;
        long remaining = mRemaining[k];
        int exponent = 0;
        do {
          remaining /= p;
          ++exponent;
        } while (remaining % p == 0);
        mRemaining[k] = remaining;
        mCounts[k] *= localCount(p, exponent);
      }
    }
    for (int k = 0; k < mRemaining.length; ++k) {
      final long p = mRemaining[k];
      if (p > 1) {
        mCounts[k] *= localCount(p, 1);
      }
    }
  }

  /**
   * Return the count of distinct Gaussian divisors up to units.
   * @param index index in the current segment
   * @return count
   */
  public long count(final int index) {
    return mCounts[index];
  }
}
