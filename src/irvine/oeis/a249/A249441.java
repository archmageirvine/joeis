package irvine.oeis.a249;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A249441 a(n) is the smallest prime whose square divides at least one entry in the n-th row of Pascal's triangle, or 0 if there is no such prime.
 * @author Gregory Morse
 */
public class A249441 extends Sequence0 {

  private final Fast mPrime = new Fast();
  private long mN = -1;

  // If e = v_p(n+1), the first e base-p digits of n are p-1.
  // By Kummer the first possible pair of borrows ends at p^(e+2).
  // Taking k = 1 + n mod p^(e+2) realizes both, provided that power is <= n.
  static long column(final long n, final long p) {
    long q = p * p;
    long m = n + 1;
    while (m % p == 0) {
      if (q > n / p) {
        return 0;
      }
      q *= p;
      m /= p;
    }
    return n % q + 1;
  }

  @Override
  public Z next() {
    ++mN;
    for (long p = 2; p <= mN / p; p = mPrime.nextPrime(p)) {
      if (column(mN, p) != 0) {
        return Z.valueOf(p);
      }
    }
    return Z.ZERO;
  }
}
