package irvine.oeis.a402;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402509 allocated for Jaspal Gupta.
 * @author Sean A. Irvine
 */
public class A402509 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN = 1;

  @Override
  public Z next() {
    mN += 2;
    long count = 0;
    for (long p1 = 3; p1 < mN - 5; p1 = mPrime.nextPrime(p1)) {
      final long rem = mN - p1;
      if (mPrime.isPrime(rem + 1)) {
        for (long p2 = 3; p2 <= rem / 2; p2 = mPrime.nextPrime(p2)) {
          if (mPrime.isPrime(rem - p2)) {
            ++count;
          }
        }
      }
    }
    return Z.valueOf(count);
  }
}
