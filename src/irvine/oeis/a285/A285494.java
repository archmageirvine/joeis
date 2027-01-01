package irvine.oeis.a285;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A285494 Numbers k such that digit sum of k = number of distinct prime factors of k.
 * @author Gregory Morse
 */
public class A285494 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mPending = new TreeSet<>();
  private int mDigits = 0;
  private int mFirst = 9;

  private boolean matches(long n, int count) {
    for (long p = 2; count >= 3; p = mPrime.nextPrime(p)) {
      // The remaining count distinct prime factors are all at least p.
      long bound = n;
      for (int j = 0; j < count; ++j) {
        bound /= p;
        if (bound == 0) {
          return false;
        }
      }
      if (n % p == 0) {
        do {
          n /= p;
        } while (n % p == 0);
        --count;
      }
    }
    return Functions.OMEGA.i(n) == count;
  }

  private void search(final long n, final int len, final int sum, final int target) {
    if (len == 0) {
      if (matches(n, target)) {
        mPending.add(Z.valueOf(n));
      }
      return;
    }
    for (int d = Math.max(0, sum - 9 * (len - 1)); d <= Math.min(9, sum); ++d) {
      search(Math.addExact(Math.multiplyExact(n, 10), d), len - 1, sum - d, target);
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      if (++mFirst == 10) {
        ++mDigits;
        mFirst = 1;
      }
      final Z limit = Z.TEN.pow(mDigits - 1).multiply(mFirst + 1);
      for (int k = mFirst; Functions.PRIMORIAL_COUNT.z(k).compareTo(limit) < 0; ++k) {
        search(mFirst, mDigits - 1, k - mFirst, k);
      }
    }
    return mPending.pollFirst();
  }
}
