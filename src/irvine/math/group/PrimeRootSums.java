package irvine.math.group;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;

/**
 * Representations as a prime plus one of its primitive roots.
 * @author Gregory Morse
 */
public final class PrimeRootSums {

  private static final int CACHED_MODULI = 16384;
  private final Fast mPrime = new Fast();
  private final boolean mPrimeRoot;
  private final Map<Long, PrimitiveRoots> mRoots = new HashMap<>();
  private int[] mCounts = new int[0];

  /**
   * Prepare the representation counts.
   * @param primeRoot require the primitive root to be prime as well
   */
  public PrimeRootSums(final boolean primeRoot) {
    mPrimeRoot = primeRoot;
  }

  private PrimitiveRoots roots(final long p) {
    PrimitiveRoots roots = mRoots.get(p);
    if (roots == null) {
      if (mRoots.size() >= CACHED_MODULI) {
        mRoots.clear();
      }
      roots = new PrimitiveRoots(p);
      mRoots.put(p, roots);
    }
    return roots;
  }

  /**
   * Find the least prime in a representation, or zero if none exists.
   * @param n number to represent
   * @return the least prime
   */
  public long least(final long n) {
    if (n <= 2) {
      return 0;
    }
    final long root = Functions.SQRT.l(n);
    if (root * root == n) {
      // Modulo an odd prime a square cannot be a generator; 2 + 1 = 3.
      return 0;
    }
    for (long p = mPrime.nextPrime(n / 2); p < n; p = mPrime.nextPrime(p)) {
      final long r = n - p;
      if ((!mPrimeRoot || mPrime.isPrime(r)) && roots(p).contains(r)) {
        return p;
      }
    }
    return 0;
  }

  private void rebuild(final int limit) {
    final int[] counts = new int[limit];
    for (int p = 2; p < limit - 1; p = (int) mPrime.nextPrime(p)) {
      final int prime = p;
      new PrimitiveRoots(prime).forEach(r -> {
        final long n = prime + r;
        if (n < limit && (!mPrimeRoot || mPrime.isPrime(r))) {
          ++counts[(int) n];
        }
      });
    }
    mCounts = counts;
  }

  /**
   * Count representations, caching coefficients in geometrically growing batches.
   * @param n number to represent
   * @return the number of representations
   */
  public int count(final int n) {
    if (n >= mCounts.length) {
      int limit = Math.max(16, mCounts.length);
      while (n >= limit) {
        limit = Math.multiplyExact(limit, 2);
      }
      rebuild(limit);
    }
    return mCounts[n];
  }
}
