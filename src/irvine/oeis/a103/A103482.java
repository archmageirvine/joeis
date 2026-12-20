package irvine.oeis.a103;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A103482 Least k such that d(k) &gt; product_{i=1..n} d(k-i)*d(k+i), where d(k) is the number of divisors of k.
 * @author Georg Fischer
 */
public class A103482 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private int mN = 0;
  private long mBest;
  private long mMin;

  private boolean is(final long k, long d) {
    // Dividing d(k)-1 avoids overflow in the product of the neighbors.
    --d;
    for (int j = 1; j <= mN && d != 0; ++j) {
      d /= Functions.SIGMA0.l(k - j);
      d /= Functions.SIGMA0.l(k + j);
    }
    return d > 0;
  }

  private void search(final long k, final long d, final long prev) {
    if (k > 18 + mN && d > mMin && is(k, d)) {
      mBest = k;
      return;
    }
    for (long p = mPrime.nextPrime(prev); p <= (mBest - 1) / k; p = mPrime.nextPrime(p)) {
      // Each additional prime factor (with multiplicity) at most doubles d.
      long bound = d;
      for (long r = (mBest - 1) / k; r >= p && bound <= mMin; r /= p) {
        bound *= 2;
      }
      if (bound <= mMin) {
        break;
      }
      long v = k;
      for (long e = 2; v <= (mBest - 1) / p; ++e) {
        v *= p;
        search(v, d * e, p);
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    for (long k = mN + 1; k <= 18 + mN; ++k) {
      if (is(k, Functions.SIGMA0.l(k))) {
        return Z.valueOf(k);
      }
    }
    // Above 18, d(v) >= 2 times a factor 2 for each of 2 and 3 dividing v.
    // On either side there are at least floor(n/p) multiples of p.
    mMin = Z.ONE.shiftLeft(2 * (mN + mN / 2 + mN / 3)).longValueExact();
    for (long limit = 32; ; limit = Math.multiplyExact(limit, 4)) {
      mBest = limit;
      search(1, 1, 1);
      if (mBest < limit) {
        return Z.valueOf(mBest);
      }
    }
  }
}
