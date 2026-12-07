package irvine.oeis.a399;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A399669 Number of primes p &lt; 2*n that do not appear in any Goldbach partition of 2*n, but appear in at least one Goldbach partition of 2*n + 2.
 * @author Sean A. Irvine
 */
public class A399669 extends Sequence3 {

  private final Fast mPrime = new Fast();
  private long mN = 4;

  @Override
  public Z next() {
    mN += 2;
    long cnt = 0;
    for (long p = 3; p < mN; p = mPrime.nextPrime(p)) {
      if (!mPrime.isPrime(mN - p) && mPrime.isPrime(mN + 2 - p)) {
        ++cnt;
      }
    }
    return Z.valueOf(cnt);
  }
}
