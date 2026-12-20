package irvine.oeis.a258;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A258885 Primitive weird numbers (PWNs: A002975) having 6 distinct prime factors.
 * @author Georg Fischer
 */
public class A258885 extends Sequence1 {

  private static final int FACTORS = 6;
  private final Fast mPrime = new Fast();
  private final TreeSet<Long> mHits = new TreeSet<>();
  private final long[] mPrimes = new long[FACTORS];
  private final long[] mPowers = new long[FACTORS];
  private final long[] mSums = new long[FACTORS];
  private long mLimit = 1;

  private boolean subset(final long[] d, final int k, final long target, final long total) {
    if (target == 0 || target == total) {
      return true;
    }
    if (target > total) {
      return false;
    }
    final long rest = total - d[k];
    return (d[k] <= target && subset(d, k - 1, target - d[k], rest)) || subset(d, k - 1, target, rest);
  }

  private boolean primitiveWeird(final long n, final long sigma, final int size) {
    // Every proper divisor must be deficient. A perfect or semiperfect
    // divisor makes n semiperfect, and a weird divisor rules out primitivity.
    for (int i = 0; i < FACTORS; ++i) {
      if (sigma / mSums[i] * (mSums[i] - mPowers[i]) >= 2 * (n / mPrimes[i])) {
        return false;
      }
    }
    // Complement the proposed subset of proper divisors. Only divisors
    // at most the abundance can occur in the complement.
    final long excess = sigma - 2 * n;
    final long[] d = new long[size];
    d[0] = 1;
    int count = 1;
    long total = 1;
    for (int i = 0; i < FACTORS; ++i) {
      final int len = count;
      for (int j = 0; j < len; ++j) {
        long v = d[j];
        for (long q = mPowers[i]; q > 1; q /= mPrimes[i]) {
          v *= mPrimes[i];
          if (v > excess || v == n) {
            break;
          }
          total += v;
          d[count++] = v;
        }
      }
    }
    Arrays.sort(d, 0, count);
    return !subset(d, count - 1, excess, total);
  }

  private boolean fits(long limit, final long p, final int r) {
    for (int i = 1; i < r; ++i) {
      limit /= p;
    }
    return limit >= p;
  }

  private void search(final int i, final long m, final long sigma, final int size, final long last) {
    final int r = FACTORS - i;
    // The remaining r factors can increase sigma(m)/m by less than
    // (1-1/p)^(-r). Use (1-1/p)^r >= 1-r/p to bound the next prime.
    final long high = (2 * m * r - 1) / (2 * m - sigma);
    for (long p = mPrime.nextPrime(last); p <= high && fits(mLimit / m, p, r); p = mPrime.nextPrime(p)) {
      mPrimes[i] = p;
      long power = 1;
      long sum = 1;
      for (int e = 1; fits(mLimit / m / power, p, r); ++e) {
        power *= p;
        sum += power;
        mPowers[i] = power;
        mSums[i] = sum;
        final long n = m * power;
        final long s = sigma * sum;
        if (s >= 2 * n) {
          if (r == 1 && s > 2 * n && n > mLimit / 10 && primitiveWeird(n, s, size * (e + 1))) {
            mHits.add(n);
          }
          break;
        }
        if (r > 1) {
          search(i + 1, n, s, size * (e + 1), p);
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mHits.isEmpty()) {
      mLimit = Math.multiplyExact(mLimit, 10);
      Math.multiplyExact(mLimit, 2 * FACTORS);
      search(0, 1, 1, 1, 1);
    }
    return Z.valueOf(mHits.pollFirst());
  }
}
