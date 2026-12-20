package irvine.oeis.a051;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A051999 Minimal value w such that A051953(w) = w - phi(w) is prime and w has n prime divisors.
 * @author Sean A. Irvine
 */
public class A051999 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private int mN = 0;
  private long mBest;

  // A repeated prime divides w - phi(w), and for even w > 2 the difference is even.
  // Apart from w = 4, only products of distinct odd primes need be considered.
  private void search(final int left, final long prev, final long w, final long phi) {
    for (long p = mPrime.nextPrime(prev); p <= mBest / w; p = mPrime.nextPrime(p)) {
      long bound = mBest / w;
      for (int k = 0; k < left; ++k) {
        bound /= p;
      }
      if (bound == 0) {
        return;
      }
      final long t = w * p;
      final long f = phi * (p - 1);
      if (left == 1) {
        if (mPrime.isPrime(t - f)) {
          mBest = t;
          return;
        }
      } else {
        search(left - 1, p, t, f);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.FOUR;
    }
    long limit = 1;
    while (true) {
      limit = Math.multiplyExact(limit, 2);
      mBest = limit;
      search(mN, 2, 1, 1);
      if (mBest < limit) {
        return Z.valueOf(mBest);
      }
    }
  }
}
