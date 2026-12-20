package irvine.factor.util;

import java.util.function.LongBinaryOperator;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;

/**
 * Evaluate a multiplicative function on a segment by stripping prime powers.
 * @author Gregory Morse
 */
public final class SegmentedMultiplicativeSieve {

  private final Fast mPrime = new Fast();
  private final LongBinaryOperator mPrimePower;
  private final long[] mRemaining;
  private final long[] mValues;

  /**
   * Construct the sieve.
   * @param length number of inputs in a segment
   * @param primePower value at p^e, as a function of p and e
   */
  public SegmentedMultiplicativeSieve(final int length, final LongBinaryOperator primePower) {
    if (length <= 0) {
      throw new IllegalArgumentException("Expected a positive segment length");
    }
    mRemaining = new long[length];
    mValues = new long[length];
    mPrimePower = primePower;
  }

  /**
   * Construct an Euler totient sieve.
   * @param length number of inputs in a segment
   * @return the sieve
   */
  public static SegmentedMultiplicativeSieve phi(final int length) {
    return new SegmentedMultiplicativeSieve(length, (p, e) -> {
      long value = p - 1;
      for (long j = 1; j < e; ++j) {
        value *= p;
      }
      return value;
    });
  }

  /**
   * Construct an ordinary sum-of-divisors sieve.
   * @param length number of inputs in a segment
   * @return the sieve
   */
  public static SegmentedMultiplicativeSieve sigma(final int length) {
    return new SegmentedMultiplicativeSieve(length, (p, e) -> {
      long sum = 1;
      for (long j = 0; j < e; ++j) {
        sum = Math.addExact(Math.multiplyExact(sum, p), 1);
      }
      return sum;
    });
  }

  /**
   * Construct a divisor-count sieve over the Eisenstein integers.
   * @param length number of inputs in a segment
   * @param power count divisors of each input raised to this power
   * @return the sieve
   */
  public static SegmentedMultiplicativeSieve eisensteinDivisors(final int length, final int power) {
    return new SegmentedMultiplicativeSieve(length, (p, e) -> {
      final long count = power * e + 1;
      return p == 3 ? 2 * count - 1 : p % 3 == 1 ? count * count : count;
    });
  }

  /**
   * Process consecutive integers or consecutive odd integers.
   * @param start positive first input
   * @param step one for consecutive integers, two for consecutive odd integers
   */
  public void sieve(final long start, final int step) {
    sieve(start, step, null);
  }

  /**
   * Process a segment, optionally recording the sum of distinct prime factors.
   * @param start positive first input
   * @param step one for consecutive integers, two for consecutive odd integers
   * @param sopf destination for the prime sums, or null if not needed
   */
  public void sieve(final long start, final int step, final long[] sopf) {
    if (sopf != null && sopf.length < mRemaining.length) {
      throw new IllegalArgumentException("Prime sum array too short");
    }
    if (start <= 0 || !(step == 1 || step == 2 && (start & 1) == 1)) {
      throw new IllegalArgumentException("Expected a positive interval or odd interval");
    }
    final long bound = Math.addExact(start, (long) step * (mRemaining.length - 1));
    for (int k = 0; k < mRemaining.length; ++k) {
      mRemaining[k] = start + (long) step * k;
      mValues[k] = 1;
      if (sopf != null) {
        sopf[k] = 0;
      }
    }
    final long limit = Functions.SQRT.l(bound);
    for (long p = step == 1 ? 2 : 3; p <= limit; p = mPrime.nextPrime(p)) {
      final long rem = start % p;
      final long delta = rem == 0 ? 0 : p - rem;
      final long first = step == 2 && (delta & 1) != 0 ? (delta + p) / 2 : delta / step;
      for (long j = first; j < mRemaining.length; j += p) {
        final int k = (int) j;
        long remaining = mRemaining[k];
        int e = 0;
        do {
          remaining /= p;
          ++e;
        } while (remaining % p == 0);
        mRemaining[k] = remaining;
        if (sopf != null) {
          sopf[k] += p;
        }
        mValues[k] = Math.multiplyExact(mValues[k], mPrimePower.applyAsLong(p, e));
      }
    }
    for (int k = 0; k < mRemaining.length; ++k) {
      final long p = mRemaining[k];
      if (p > 1) {
        if (sopf != null) {
          sopf[k] += p;
        }
        mValues[k] = Math.multiplyExact(mValues[k], mPrimePower.applyAsLong(p, 1));
      }
    }
  }

  /**
   * Evaluate the function at one input from the current segment.
   * @param index index in the current segment
   * @return value at that input
   */
  public long value(final int index) {
    return mValues[index];
  }
}
