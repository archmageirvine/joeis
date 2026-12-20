package irvine.oeis.a267;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002113;

/**
 * A267600 Palindromic numbers which are sum of consecutive squares in more than one way.
 * @author Georg Fischer
 */
public class A267600 extends Sequence1 {

  private final A002113 mPalindromes = new A002113();
  private final Fast mPrime = new Fast();
  private final ArrayList<Long> mPrimes = new ArrayList<>();
  private long[] mDivisors = new long[64];

  {
    mPalindromes.next(); // Skip zero.
    mPrimes.add(2L);
  }

  private boolean is(final long m) {
    // For k consecutive squares beginning at a, m = 12n = k(3(2a+k-1)^2 + k^2 - 1).
    // Only divisors k with k^3 <= m can occur.
    final long bound = (long) Math.cbrt(m) + 1;
    int size = 1;
    mDivisors[0] = 1;
    long rem = m;
    for (int j = 0; rem > 1; ++j) {
      if (j == mPrimes.size()) {
        mPrimes.add(mPrime.nextPrime(mPrimes.get(j - 1)));
      }
      final long p = mPrimes.get(j);
      if (p > bound) {
        break;
      }
      final int len = size;
      long power = 1;
      while (rem % p == 0) {
        rem /= p;
        power *= p;
        for (int i = 0; i < len; ++i) {
          final long k = mDivisors[i] * power;
          if (k <= bound) {
            if (size == mDivisors.length) {
              mDivisors = Arrays.copyOf(mDivisors, 2 * size);
            }
            mDivisors[size++] = k;
          }
        }
      }
    }
    int count = 0;
    for (int j = 0; j < size; ++j) {
      final long k = mDivisors[j];
      final long t = m / k - k * k + 1;
      if (t > 0 && t % 3 == 0) {
        final long r = (long) Math.sqrt(t / 3);
        if (r > k && ((r ^ k) & 1) != 0 && r * r == t / 3 && ++count == 2) {
          return true;
        }
      }
    }
    return false;
  }

  private static boolean isLarge(final Z m) {
    int count = 0;
    for (final Z k : Jaguar.factor(m).divisorsSorted()) {
      final Z t = m.divide(k).subtract(k.square()).add(1);
      if (t.signum() <= 0) {
        break;
      }
      if (t.mod(3) == 0) {
        final Z u = t.divide(3);
        final Z r = u.sqrt();
        if (r.compareTo(k) > 0 && r.isEven() != k.isEven() && r.square().equals(u) && ++count == 2) {
          return true;
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    while (true) {
      final Z n = mPalindromes.next();
      final Z m = n.multiply(12);
      if (m.bitLength() < Long.SIZE ? is(m.longValue()) : isLarge(m)) {
        return n;
      }
    }
  }
}
