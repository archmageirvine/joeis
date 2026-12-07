package irvine.factor.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.LongPredicate;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Minimize a positive integer with a prescribed number of divisors.
 * @author Gregory Morse
 */
public final class DivisorCountMinimum {

  private DivisorCountMinimum() { }

  /** Integer and its nonincreasing prime exponents. */
  public static final class Result {
    private final Z mValue;
    private final Z[] mExponents;

    private Result(final Z value, final Z[] exponents) {
      mValue = value;
      mExponents = exponents;
    }

    /**
     * The minimum integer.
     * @return the minimum
     */
    public Z value() {
      return mValue;
    }

    /**
     * The exponents in decreasing order.
     * @return the prime exponents
     */
    public Z[] exponents() {
      return mExponents.clone();
    }
  }

  private static Z[] divisors(Z n) {
    final FactorSequence fs = new FactorSequence();
    for (Z d = Z.TWO; !n.isOne(); d = d.equals(Z.TWO) ? Z.THREE : d.add(2)) {
      if (d.square().compareTo(n) > 0) {
        fs.add(n, FactorSequence.PRIME, 1);
        break;
      }
      int e = 0;
      while (n.mod(d).isZero()) {
        n = n.divide(d);
        ++e;
      }
      if (e != 0) {
        fs.add(d, FactorSequence.PRIME, e);
      }
    }
    return fs.divisorsSorted();
  }

  private static final class Search {
    private final Fast mPrime = new Fast();
    private final List<Long> mPrimes = new ArrayList<>();
    private final LongPredicate mAllowed;
    private final Z[] mDivisors;
    private final Z[] mExponents;
    private Result mBest = null;
    private long mLastPrime;

    private Search(final Z n, final long firstPrime, final int limit, final LongPredicate allowed) {
      mLastPrime = firstPrime - 1;
      mAllowed = allowed;
      mDivisors = divisors(n);
      mExponents = new Z[Math.min(limit, n.bitLength() - 1)];
    }

    private long prime(final int k) {
      if (k == mPrimes.size()) {
        do {
          mLastPrime = mPrime.nextPrime(mLastPrime);
        } while (!mAllowed.test(mLastPrime));
        mPrimes.add(mLastPrime);
      }
      return mPrimes.get(k);
    }

    private void search(final Z n, final Z maxFactor, final Z prefix, final int k) {
      if (n.isOne()) {
        mBest = new Result(prefix, Arrays.copyOf(mExponents, k));
        return;
      }
      if (k == mExponents.length || n.compareTo(Z.TWO) < 0) {
        return;
      }
      final long p = prime(k);
      final int log = 63 - Long.numberOfLeadingZeros(p);
      for (int j = 1; j < mDivisors.length; ++j) {
        final Z d = mDivisors[j];
        if (d.compareTo(maxFactor) > 0 || d.compareTo(n) > 0) {
          break;
        }
        final Z e = d.subtract(1);
        // The child's bit length is at least bitLength(prefix) + e*floor(log2(p)).
        if (mBest != null && e.compareTo((mBest.mValue.bitLength() - prefix.bitLength()) / log) > 0) {
          break;
        }
        if (k + 1 == mExponents.length && !d.equals(n)) {
          continue;
        }
        final Z[] qr = n.divideAndRemainder(d);
        if (qr[1].isZero()) {
          final Z value = prefix.multiply(Z.valueOf(p).pow(e));
          if (mBest == null || value.compareTo(mBest.mValue) < 0) {
            mExponents[k] = e;
            search(qr[0], d, value, k + 1);
          }
        }
      }
    }
  }

  /**
   * Choose the best nonincreasing multiplicative partition of the divisor count.
   * @param n number of divisors
   * @param firstPrime first prime to consider
   * @param limit positive bound on the number of primes used
   * @param allowed whether a prime may be used
   * @return the minimum and its prime exponents
   */
  public static Result compute(final Z n, final long firstPrime, final int limit, final LongPredicate allowed) {
    if (n.signum() <= 0 || limit <= 0) {
      throw new IllegalArgumentException();
    }
    final Search s = new Search(n, firstPrime, limit, allowed);
    s.search(n, n, Z.ONE, 0);
    return s.mBest;
  }

  /**
   * Compute the minimum using primes starting at the specified prime.
   * @param n number of divisors
   * @param firstPrime first prime that may be used
   * @return the minimum and its prime exponents
   */
  public static Result compute(final Z n, final long firstPrime) {
    return compute(n, firstPrime, Integer.MAX_VALUE, p -> true);
  }
}
