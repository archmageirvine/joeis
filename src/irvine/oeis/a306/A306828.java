package irvine.oeis.a306;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A306828 Carmichael numbers whose index is a power of 2 (see A174590).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A306828 extends LambdaSequence {

  private static final class Search {

    private final Fast mPrime = new Fast();
    private final int[] mPrimes = new int[1 << 15];
    private final TreeSet<Long> mHits = new TreeSet<>();
    private final long mBound;

    private Search(final long bound) {
      mBound = bound;
      int p = 2;
      for (int i = 0; i < mPrimes.length; ++i) {
        p = (int) mPrime.nextPrime(p);
        mPrimes[i] = p;
      }
    }

    private long lcm(final long a, final long b) {
      return a / Functions.GCD.l(a, b) * b;
    }

    // The prefix u has Carmichael function l. For a squarefree product
    // of at least three primes, test Korselt and the index together.
    private void check(final long u, final long l, final long q, final long r) {
      final long n = u * q * r;
      final long lambda = lcm(lcm(l, q - 1), r - 1);
      if ((n - 1) % lambda == 0 && Long.bitCount((n - 1) / lambda) == 1) {
        mHits.add(n);
      }
    }

    // Writing n = u*q*r, lambda(n) <= l*(q-1)*(r-1)/4 since
    // both lcms share at least the factor 2. Hence the index is
    // strictly larger than 4*u/l and is a power of two.
    private void large(final long u, final long l, final long last, final long limit) {
      final long modulus = 2 * Long.highestOneBit(4 * u / l) * l;
      for (long z = LongUtils.modInverse(u, modulus); z <= limit; z += modulus) {
        if (z > last * last) {
          for (final long q : mPrimes) {
            if (q * q >= z) {
              break;
            }
            if (z % q == 0) {
              if (q > last && mPrime.isPrime(z / q)) {
                check(u, l, q, z / q);
              }
              break;
            }
          }
        }
      }
    }

    // Even divisors of n by extending the divisors of n/2.
    private int divisors(final long n, final long[] values) {
      values[0] = 2;
      int count = 1;
      long t = n / 2;
      for (int k = -1; ; ++k) {
        final long p = k == -1 ? 2 : mPrimes[k];
        if (p * p > t) {
          if (t != 1) {
            for (int j = 0; j < count; ++j) {
              values[count + j] = values[j] * t;
            }
            count *= 2;
          }
          return count;
        }
        final int old = count;
        while (t % p == 0) {
          t /= p;
          for (int j = 0; j < old; ++j) {
            values[count] = values[count - old] * p;
            ++count;
          }
        }
      }
    }

    private final long[] mD = new long[1 << 13];
    private final long[] mH = new long[1 << 13];

    // Put q = 1+d*x, r = 1+d*y, gcd(x,y)=1, h = gcd(l,d*x*y).
    // Korselt implies d | u-1. With index k a power of 2,
    // (k*l-d*h*u)*x*y = h*(u*(x+y)+(u-1)/d).
    private void small(final long u, final long l, final long last, final long limit) {
      final int nd = divisors(u - 1, mD);
      final int nh = divisors(l, mH);
      final long root = Functions.SQRT.l(limit);
      for (int i = 0; i < nd; ++i) {
        final long d = mD[i];
        if (d >= root) {
          continue;
        }
        final long min = (last - 1) / d + 1;
        final long max = (root - 1) / d;
        for (int j = 0; j < nh; ++j) {
          final long h = mH[j];
          if (d * h > limit) {
            continue;
          }
          final long a = h * u;
          final long b = h * ((u - 1) / d);
          // The ratio k*l/(d*h*u) is less than (1+1/last)^2 < 2,
          // so only the next power of two is possible.
          final long delta = 2 * Long.highestOneBit(d * a / l) * l - d * a;
          final long low = Math.max(min, a / delta + 1);
          final long high = Math.min(max, (2 * a + b / min) / delta);
          for (long x = low; x <= high; ++x) {
            final long den = delta * x - a;
            final long num = a * x + b;
            if (num % den == 0) {
              final long y = num / den;
              final long q = d * x + 1;
              if (x < y && y <= (limit / q - 1) / d && mPrime.isPrime(q)) {
                final long r = d * y + 1;
                if (mPrime.isPrime(r)) {
                  check(u, l, q, r);
                }
              }
            }
          }
        }
      }
    }

    private void search(final long u, final long l, final long last, final int start) {
      final long limit = mBound / u;
      if (u > 1) {
        if (u < 1L << 24) {
          small(u, l, last, limit);
        } else {
          large(u, l, last, limit);
        }
      }
      for (int j = start; j < mPrimes.length; ++j) {
        final long p = mPrimes[j];
        if (p * p * p > limit) {
          break;
        }
        if (Functions.GCD.l(u, p - 1) == 1) {
          search(u * p, lcm(l, p - 1), p, j + 1);
        }
      }
    }

    private Z find(final long index) {
      search(1, 1, 1, 0);
      if (mHits.size() < index) {
        throw new UnsupportedOperationException("search bound exceeded");
      }
      for (int k = 1; k < index; ++k) {
        mHits.pollFirst();
      }
      return Z.valueOf(mHits.first());
    }
  }

  /**
   * Search without the cached terms.
   * @param n index
   * @return the n-th matching Carmichael number
   */
  public static Z compute(final long n) {
    if (n < 1 || n > 3) {
      throw new UnsupportedOperationException("no further terms known");
    }
    return new Search(1L << (n == 3 ? 55 : 36)).find(n);
  }

  /** Construct the sequence. */
  public A306828() {
    // The full 2^55 search for the third term takes over a minute.
    super(1, n -> n == 3 ? Z.valueOf(32713826587115521L) : compute(n));
  }
}
