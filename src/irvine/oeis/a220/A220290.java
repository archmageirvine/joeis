package irvine.oeis.a220;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A220290 4-hyperperfect numbers: n = 4*(sigma(n)-n-1) + 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A220290 extends LambdaSequence {

  private static final class Search {

    private final Fast mPrime = new Fast();
    private final TreeSet<Z> mPending = new TreeSet<>();
    private Z mLower = Z.ONE;
    private Z mUpper = Z.ONE;

    // If m*p^3 exceeds the bound, only p^2 and p*q with q > p remain.
    // Solve the linear equation for q without allocating large integers
    // for every prime. The caller bounds both products by 5*m*(high+1).
    private void pairs(final Z m, final long a, final long d, final long first, final long high) {
      // Testing divisibility before primality avoids generating almost all large primes.
      for (long p = first; p <= high; p += 2) {
        final long u = d * p - a;
        if (p % 3 == 2 && (a - 3) % u == 0 && (a - 3) / u == p && mPrime.isPrime(p)) {
          final Z n = m.multiply(p).multiply(p);
          if (n.compareTo(mLower) > 0) {
            mPending.add(n);
          }
        }
        final long v = a * (p + 1) - 3;
        if (p % 3 == 1 && v % u == 0) {
          final long q = v / u;
          if (q > p && q % 3 == 1 && mPrime.isPrime(p)) {
            final Z n = m.multiply(p).multiply(q);
            if (n.compareTo(mLower) > 0 && n.compareTo(mUpper) <= 0 && mPrime.isPrime(q)) {
              mPending.add(n);
            }
          }
        }
      }
    }

    // For a proper unitary divisor m of a solution, a = 4*sigma(m) < 5*m.
    private void search(final Z m, final Z a, final long last) {
      final Z d = m.multiply(5).subtract(a);
      // If just one prime remains, 5*m*p+3 = a*(p+1).
      final Z[] qr = a.subtract(3).divideAndRemainder(d);
      if (qr[1].isZero() && qr[0].compareTo(last) > 0) {
        final Z candidate = m.multiply(qr[0]);
        if (candidate.compareTo(mLower) > 0 && candidate.compareTo(mUpper) <= 0 && qr[0].isProbablePrime()) {
          mPending.add(candidate);
        }
      }

      // Otherwise the next prime p must satisfy p*d > a: if not, even
      // the first power reaches 5*m*p and any further factor overshoots.
      final Z limit = mUpper.divide(m);
      final Z low = a.divide(d).max(last);
      final Z start = low.add(1);
      if (start.square().compareTo(limit) > 0) {
        return;
      }
      // With at most k factors left, 5*m/a < (p/(p-1))^k.
      // Bernoulli's inequality gives 1-k/p < a/(5*m).
      int k = 2;
      for (Z t = start.pow(3); t.compareTo(limit) <= 0; t = t.multiply(start)) {
        ++k;
      }
      final long high = limit.sqrt().min(m.multiply(5L * k).divide(d)).longValueExact();
      if (low.compareTo(high) >= 0) {
        return;
      }
      if (k == 2 && m.multiply(5).multiply(Z.valueOf(high).add(1)).bitLength() < Long.SIZE) {
        pairs(m, a.longValueExact(), d.longValueExact(), (low.longValueExact() + 1) | 1L, high);
        return;
      }
      for (long p = mPrime.nextPrime(low.longValueExact()); p <= high; p = mPrime.nextPrime(p)) {
        if (k == 2 || m.multiply(p).multiply(p).multiply(p).compareTo(mUpper) > 0) {
          if (m.multiply(5).multiply(Z.valueOf(high).add(1)).bitLength() < Long.SIZE) {
            pairs(m, a.longValueExact(), d.longValueExact(), p, high);
            return;
          }
        }
        Z s = a;
        for (Z n = m.multiply(p); n.compareTo(mUpper) <= 0; n = n.multiply(p)) {
          s = s.multiply(p).add(a);
          final int cmp = s.compareTo(n.multiply(5));
          if (cmp >= 0) {
            if (n.compareTo(mLower) > 0 && s.equals(n.multiply(5).add(3))) {
              mPending.add(n);
            }
            break;
          }
          // No solution contains 3, so 4*sigma(n) = 5*n+3 excludes
          // factors 3 and 5 from sigma of every unitary divisor.
          if (s.mod(3) != 0 && s.mod(5) != 0 && n.multiply(p).compareTo(mUpper) <= 0) {
            search(n, s, p);
          }
        }
      }
    }

    private Z advance() {
      while (mPending.isEmpty()) {
        mLower = mUpper;
        // When q = 5^k - 4 is prime, q*5^(k-1) is a known solution.
        // Use this family only to cap a search interval, never to skip candidates.
        mUpper = mUpper.multiply(10);
        for (Z t = Z.FIVE; t.square().compareTo(mUpper.multiply(5).add(t.multiply(4))) <= 0; t = t.multiply(5)) {
          final Z q = t.subtract(4);
          final Z candidate = t.divide(5).multiply(q);
          if (candidate.compareTo(mLower) > 0 && q.isProbablePrime()) {
            mUpper = candidate;
            break;
          }
        }
        // A factor 2 or 3 alone makes sigma(n)/n too large for a composite.
        search(Z.ONE, Z.FOUR, 3);
      }
      return mPending.pollFirst();
    }
  }

  /**
   * Search without the cached third term.
   * @param n index
   * @return the n-th 4-hyperperfect number
   */
  public static Z compute(final long n) {
    if (n < 1 || n > 3) {
      throw new UnsupportedOperationException("no further terms known");
    }
    final Search search = new Search();
    for (int k = 1; k < n; ++k) {
      search.advance();
    }
    return search.advance();
  }

  /** Construct the sequence. */
  public A220290() {
    // The full exclusion search for the third term is slow.
    super(1, n -> n == 3 ? new Z("186264514898681640625") : compute(n));
  }
}
