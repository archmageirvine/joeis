package irvine.oeis.base;

import java.util.stream.IntStream;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Prime counts in the units modulo 10, tabulated at the distinct floor quotients of a limit.
 * @author Gregory Morse
 */
final class DecimalPrimeCounts {

  private static final int[] RESIDUES = {1, 3, 9, 7};
  private static final int[] EXPONENTS = {0, 0, 3, 1, 2, 0, 0, 3, 1, 2};

  private final long mLimit;
  private final int mRoot;
  private final int mHigh;
  private final int mWide;
  private final int[] mCounts;
  private final long[] mLarge;
  private final int[] mPrimes;

  DecimalPrimeCounts(final long limit) {
    mLimit = limit;
    mRoot = Z.valueOf(limit).sqrt().intValueExact();
    mHigh = (int) (limit / (mRoot + 1));
    // Only the first few quotient rows can begin with counts above Integer.MAX_VALUE.
    mWide = (int) Math.min(mHigh, limit / (10L * (Integer.MAX_VALUE - 1)));
    mCounts = new int[4 * (mRoot + mHigh + 1)];
    mLarge = new long[4 * (mWide + 1)];
    for (int k = 1; k <= mRoot; ++k) {
      init(k, k);
    }
    for (int j = mWide + 1; j <= mHigh; ++j) {
      init(mRoot + j, limit / j);
    }
    for (int j = 1; j <= mWide; ++j) {
      for (int e = 0; e < RESIDUES.length; ++e) {
        mLarge[4 * j + e] = initial(limit / j, e);
      }
    }
    final Fast prime = new Fast();
    final IntStream.Builder small = IntStream.builder();
    for (int p = 3; p <= mRoot; p = (int) prime.nextPrime(p)) {
      if (p != 5) {
        sieve(p);
        small.add(p);
      }
    }
    mPrimes = small.build().toArray();
  }

  private static long initial(final long x, final int e) {
    return (x + 10 - RESIDUES[e]) / 10 - (e == 0 ? 1 : 0);
  }

  private void init(final int index, final long value) {
    for (int e = 0; e < RESIDUES.length; ++e) {
      mCounts[4 * index + e] = (int) initial(value, e);
    }
  }

  static int exponent(final int digit) {
    return EXPONENTS[digit];
  }

  int[] primes() {
    return mPrimes;
  }

  long count(final long x, final int e) {
    if (x <= mRoot) {
      return mCounts[4 * (int) x + e];
    }
    final int j = (int) (mLimit / x);
    return j <= mWide ? mLarge[4 * j + e] : mCounts[4 * (mRoot + j) + e];
  }

  private void subtract(final int target, final int source, final int shift, final int[] below) {
    mCounts[target] -= mCounts[source + (-shift & 3)] - below[0];
    mCounts[target + 1] -= mCounts[source + ((1 - shift) & 3)] - below[1];
    mCounts[target + 2] -= mCounts[source + ((2 - shift) & 3)] - below[2];
    mCounts[target + 3] -= mCounts[source + ((3 - shift) & 3)] - below[3];
  }

  private void sieve(final int p) {
    final int shift = exponent(p % 10);
    final long square = (long) p * p;
    final int end = (int) Math.min(mHigh, mLimit / square);
    final int split = Math.min(end, mHigh / p);
    final int[] below = new int[4];
    for (int e = 0; e < RESIDUES.length; ++e) {
      below[e] = mCounts[4 * (p - 1) + ((e - shift) & 3)];
    }
    // Visit descending arguments, removing p*q only for q >= p.
    for (int j = 1; j <= Math.min(end, mWide); ++j) {
      final long q = mLimit / ((long) j * p);
      for (int e = 0; e < RESIDUES.length; ++e) {
        mLarge[4 * j + e] -= count(q, (e - shift) & 3) - below[e];
      }
    }
    for (int j = mWide + 1; j <= split; ++j) {
      subtract(4 * (mRoot + j), 4 * (mRoot + j * p), shift, below);
    }
    for (int j = Math.max(mWide, split) + 1; j <= end; ++j) {
      subtract(4 * (mRoot + j), 4 * (int) (mLimit / ((long) j * p)), shift, below);
    }
    // The correction is constant throughout each interval with floor(k/p) = q.
    int hi = mRoot;
    for (int q = mRoot / p; q >= p; --q) {
      final int source = 4 * q;
      final int d0 = mCounts[source + (-shift & 3)] - below[0];
      final int d1 = mCounts[source + ((1 - shift) & 3)] - below[1];
      final int d2 = mCounts[source + ((2 - shift) & 3)] - below[2];
      final int d3 = mCounts[source + ((3 - shift) & 3)] - below[3];
      final int lo = q * p;
      for (; hi >= lo; --hi) {
        final int k = 4 * hi;
        mCounts[k] -= d0;
        mCounts[k + 1] -= d1;
        mCounts[k + 2] -= d2;
        mCounts[k + 3] -= d3;
      }
    }
  }
}
