package irvine.oeis.a110;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Conjectural;
import irvine.oeis.Sequence1;

/**
 * A110499 Largest k such that n is the highest power in the factorization of binomial(2k,k).
 * @author Georg Fischer
 */
public class A110499 extends Sequence1 implements Conjectural {

  private final Fast mPrime = new Fast();
  private final long[] mMax = new long[4];
  private int mN = 0;

  // By Kummer's theorem the exponent of p counts carries in k + k in base p.
  private int height(final long k, final int ones) {
    int max = ones;
    // Primes above sqrt(2k) contribute at most one carry.
    for (long p = 3; p <= Long.divideUnsigned(k << 1, p); p = mPrime.nextPrime(p)) {
      int carry = 0;
      int count = 0;
      for (long t = k; t != 0; t /= p) {
        carry = 2 * (t % p) + carry >= p ? 1 : 0;
        count += carry;
        if (count >= mMax.length) {
          return count;
        }
      }
      max = Math.max(max, count);
    }
    return max;
  }

  // The exponent of 2 is the population count, so at most three bits are set.
  private void search(final long k, final long bit, final int ones) {
    for (long b = bit; b > 0; b <<= 1) {
      final long candidate = k | b;
      final int h = height(candidate, ones);
      if (h < mMax.length) {
        mMax[h] = Math.max(mMax[h], candidate);
      }
      if (ones + 1 < mMax.length) {
        search(candidate, b << 1, ones + 1);
      }
    }
  }

  @Override
  public Z next() {
    if (mN == 0) {
      // Exhaust all positive signed longs. Larger k are not excluded in general.
      search(0, 1, 1);
    }
    if (++mN >= mMax.length) {
      throw new UnsupportedOperationException("No further terms known");
    }
    return Z.valueOf(mMax[mN]);
  }
}
