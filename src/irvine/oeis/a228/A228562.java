package irvine.oeis.a228;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A228562 Composite numbers k that are not prime powers such that binomial(2k-1, k-1) is congruent to 1 (mod k).
 * @author Georg Fischer
 */
public class A228562 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Long> mTerms = new TreeSet<>();
  private long mLimit = 1;
  private int[] mCentral;
  private int[] mFirst;
  private int[] mNext;

  private static long multiply(final long a, final long b, final long mod) {
    return mod <= LongUtils.MODLIMIT ? a * b % mod : LongUtils.modMultiply(a, b, mod);
  }

  // Check C(2n,n) = 2 modulo a prime power. There must be no carries in
  // base p. In the p-free factorial quotients complete blocks cancel.
  private boolean matches(final long n, final long p, final long mod) {
    long num = 1;
    long den = 1;
    for (long t = n; t != 0; t /= p) {
      final long r = t % mod;
      if (r > mod / 2) {
        return false;
      }
      for (long i = 1; i <= 2 * r; ++i) {
        if (i % p != 0) {
          num = multiply(num, i, mod);
          if (i <= r) {
            den = multiply(den, i, mod);
          }
        }
      }
    }
    return num == multiply(2, multiply(den, den, mod), mod);
  }

  private boolean accept(final long n, final int p) {
    long m = n / p;
    boolean repeated = false;
    while (m % p == 0) {
      m /= p;
      repeated = true;
    }
    if (m <= p) {
      return false;
    }
    if (!repeated && m < (long) p * p) {
      return mPrime.isPrime(m) && matches(n, m, m);
    }
    for (long q = 3; q <= m / q; q = mPrime.nextPrime(q)) {
      if (m % q == 0) {
        if (q < p || !matches(n, q, q)) {
          return false;
        }
        m /= q;
        while (m % q == 0) {
          m /= q;
          repeated = true;
        }
      }
    }
    if (m > 1 && (m < p || !matches(n, m, m))) {
      return false;
    }
    if (repeated) {
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z q : fs.toZArray()) {
        final int e = fs.getExponent(q);
        if (e > 1 && !matches(n, q.longValueExact(), q.pow(e).longValueExact())) {
          return false;
        }
      }
    }
    return true;
  }

  // Write n = p*(p*h+j) with p its least prime factor. Lucas's theorem
  // fixes C(2j,j) modulo p from the product for the higher digits h.
  private void search(final int p, final long h, final long product) {
    final long bound = mLimit / p;
    if (h != 0) {
      final long base = h * p;
      for (int j = mFirst[(int) product]; j >= 0; j = mNext[j]) {
        final long m = base + j;
        if ((m & 1) != 0 && m <= bound && m > mLimit / 2 / p && accept(m * p, p)) {
          mTerms.add(m * p);
        }
      }
    }
    final long max = Math.min(p / 2, bound / p - h * p);
    for (int j = h == 0 ? 1 : 0; j <= max; ++j) {
      search(p, h * p + j, product * mCentral[j] % p);
    }
  }

  private void generate(final int p) {
    final int[] inverse = new int[p];
    inverse[1] = 1;
    for (int k = 2; k < p; ++k) {
      inverse[k] = (int) (p - (long) (p / k) * inverse[p % k] % p);
    }
    mCentral = new int[p / 2 + 1];
    mCentral[0] = 1;
    mFirst = new int[p];
    Arrays.fill(mFirst, -1);
    mNext = new int[mCentral.length];
    for (int j = 0; j < mCentral.length; ++j) {
      if (j != 0) {
        mCentral[j] = (int) ((4L * j - 2) * mCentral[j - 1] % p * inverse[j] % p);
      }
      final int key = (int) (2L * inverse[mCentral[j]] % p);
      mNext[j] = mFirst[key];
      mFirst[key] = j;
    }
    search(p, 0, 1);
  }

  @Override
  public Z next() {
    // For even n, C(2n-1,n-1) is odd only when n is a power of two.
    while (mTerms.isEmpty()) {
      mLimit = Math.multiplyExact(mLimit, 2);
      for (long p = 3; p <= mLimit / p; p = mPrime.nextPrime(p)) {
        generate(Math.toIntExact(p));
      }
    }
    return Z.valueOf(mTerms.pollFirst());
  }
}
