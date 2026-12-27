package irvine.oeis.a058;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.factor.prime.PrimeCountSieve;
import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.cr.functions.CrFunctions;
import irvine.math.z.Z;
import irvine.oeis.a007.A007097;

/**
 * A058316 Apply inverse of "INVERT" transform to A007097, i.e.; the coefficients of the series 1/(1 + 2x + 3x^2 + 5x^3 + 11x^4 + 31x^5 + 127x^6 + 709x^7 ... ).
 * @author Sean A. Irvine
 */
public class A058316 extends A007097 {

  private static final int CACHE_OFFSET = 15;
  // Slow intermediate terms of A007097 computed by prime, not the inverse coefficients.
  private static final long[] CACHE = {2428095424619L, 75063692618249L, 2586559730396077L};
  private final boolean mUseCache;
  private final List<Z> mPrimes = new ArrayList<>();
  private final List<Z> mTerms = new ArrayList<>();

  /** Construct the sequence. */
  public A058316() {
    this(true);
  }

  /**
   * Construct the sequence, optionally bypassing the verified slow-term cache.
   * @param useCache true to use the verified cache
   */
  public A058316(final boolean useCache) {
    mUseCache = useCache;
  }

  // Invert li by Newton iteration only for the starting point. The exact
  // prime count and a segmented sieve in either direction determine the rank.
  private static Z prime(final long n) {
    long x = Math.round(n * Math.log(n));
    for (int k = 0; k < 4; ++k) {
      final double li = Math.scalb(CrFunctions.LI.cr(x).getApprox(-64).doubleValue(), -64);
      x += Math.round((n - li) * Math.log(x));
    }
    final long rank = PrimeCountSieve.count(x);
    final boolean forward = rank < n;
    long remaining = forward ? n - rank : rank - n + 1;
    final int size = (int) Math.min(x, 1 << 24);
    long start = forward ? x + 1 : x - size + 1;
    while (true) {
      final long lo = Math.max(2, start);
      final long hi = start + size;
      final BitSet composite = new BitSet(size);
      final SegmentedPrimeIterator primes = new SegmentedPrimeIterator();
      for (long p = primes.nextPrime(); p <= (hi - 1) / p; p = primes.nextPrime()) {
        for (long k = Math.max(p * p, ((lo + p - 1) / p) * p); k < hi; k += p) {
          composite.set((int) (k - lo));
        }
      }
      final int len = (int) (hi - lo);
      for (int i = forward ? 0 : len - 1; i >= 0 && i < len; i += forward ? 1 : -1) {
        if (!composite.get(i) && --remaining == 0) {
          return Z.valueOf(lo + i);
        }
      }
      start += forward ? size : -size;
    }
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    if (mUseCache && n >= CACHE_OFFSET && n - CACHE_OFFSET < CACHE.length) {
      mPrimes.add(Z.valueOf(CACHE[n - CACHE_OFFSET]));
    } else {
      mPrimes.add(n < 9 ? super.next() : prime(mPrimes.get(n - 1).longValueExact()));
    }
    Z t = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      t = t.subtract(mPrimes.get(k).multiply(mTerms.get(n - k)));
    }
    mTerms.add(t);
    return t;
  }
}
