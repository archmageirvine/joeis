package irvine.oeis.a306;

import irvine.factor.prime.Fast;
import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A306657 Least primary Carmichael number (A324316) with n prime factors, or -1 if no such number exists.
 * @author Georg Fischer
 */
public class A306657 extends AbstractSequence {

  private final Fast mPrime = new Fast();
  private long[] mFactors = new long[2];
  private long mBest;

  /** Construct the sequence. */
  public A306657() {
    super(3);
  }

  private boolean isPrimary(final long n) {
    for (final long p : mFactors) {
      if (Functions.DIGIT_SUM.l(p, n / p) != p) {
        return false;
      }
    }
    return true;
  }

  private void search(final int k, final long m, final long lambda, final long last) {
    if (k == mFactors.length - 1) {
      // Korselt's criterion: the final prime p satisfies m*p = 1 (mod lambda)
      // and p-1 divides m-1. Thus p <= m and only one residue class is needed.
      final long bound = Math.min(m, (mBest - 1) / m);
      if (last < bound) {
        long p = LongUtils.modInverse(m, lambda);
        if (p <= last) {
          p += ((last - p) / lambda + 1) * lambda;
        }
        for (; p <= bound; p += lambda) {
          if ((m - 1) % (p - 1) == 0 && mPrime.isPrime(p)) {
            mFactors[k] = p;
            if (isPrimary(m * p)) {
              mBest = m * p;
              return;
            }
          }
        }
      }
      return;
    }
    for (long p = mPrime.nextPrime(last); ; p = mPrime.nextPrime(p)) {
      // The remaining primes are increasing. Also gcd(m, lambda) must stay 1.
      long bound = (mBest - 1) / m;
      for (int j = k + 1; j < mFactors.length; ++j) {
        bound /= p;
      }
      if (p > bound) {
        return;
      }
      if (Functions.GCD.l(m, p - 1) == 1) {
        mFactors[k] = p;
        search(k + 1, m * p, Functions.LCM.l(lambda, p - 1), p);
      }
    }
  }

  @Override
  public Z next() {
    mFactors = new long[mFactors.length + 1];
    long limit = 1;
    do {
      limit = Math.multiplyExact(limit, 10);
      mBest = limit;
      search(0, 1, 1, 2);
    } while (mBest == limit);
    return Z.valueOf(mBest);
  }
}
