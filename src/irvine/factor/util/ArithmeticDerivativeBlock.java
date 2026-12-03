package irvine.factor.util;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Segmented sieve for the arithmetic derivative and squarefreeness.
 * @author Gregory Morse
 */
public final class ArithmeticDerivativeBlock {

  private final Fast mPrime = new Fast();
  private final long[] mRest;
  private final long[] mDerivative;
  private final boolean[] mRepeated;
  private long mStart;

  /**
   * Allocate a reusable block.
   * @param size number of consecutive positive integers in a block
   */
  public ArithmeticDerivativeBlock(final int size) {
    mRest = new long[size];
    mDerivative = new long[size];
    mRepeated = new boolean[size];
  }

  private void add(final int k, final long quotient, final int exponent) {
    final long d = mDerivative[k];
    if (d >= 0) {
      mDerivative[k] = quotient > (Long.MAX_VALUE - d) / exponent ? -1 : d + quotient * exponent;
    }
  }

  /**
   * Compute the next block.
   * @param start first positive integer in the block
   */
  public void sieve(final long start) {
    if (start <= 0) {
      throw new IllegalArgumentException("Positive block start required");
    }
    mStart = start;
    final long end = Math.addExact(start, mRest.length - 1);
    Arrays.fill(mDerivative, 0);
    Arrays.fill(mRepeated, false);
    for (int k = 0; k < mRest.length; ++k) {
      mRest[k] = start + k;
    }
    for (long p = 2; p <= end / p; p = mPrime.nextPrime(p)) {
      for (long j = (p - start % p) % p; j < mRest.length; j += p) {
        final int k = (int) j;
        int exponent = 0;
        do {
          mRest[k] /= p;
          ++exponent;
        } while (mRest[k] % p == 0);
        mRepeated[k] |= exponent > 1;
        add(k, (start + k) / p, exponent);
      }
    }
    for (int k = 0; k < mRest.length; ++k) {
      if (mRest[k] > 1) {
        add(k, (start + k) / mRest[k], 1);
      }
    }
  }

  /**
   * Test squarefreeness at a position in the computed block.
   * @param k position
   * @return whether the integer is squarefree
   */
  public boolean isSquareFree(final int k) {
    return !mRepeated[k];
  }

  /**
   * Return the derivative in machine-word form when representable.
   * @param k position
   * @return derivative or -1 on overflow
   */
  public long longValue(final int k) {
    return mDerivative[k];
  }

  /**
   * Return the exact arithmetic derivative.
   * @param k position
   * @return arithmetic derivative
   */
  public Z value(final int k) {
    final long d = longValue(k);
    return d >= 0 ? Z.valueOf(d) : Functions.ARD.z(mStart + k);
  }
}
