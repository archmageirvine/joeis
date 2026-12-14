package irvine.oeis.a087;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087770 "Lonely primes": those primes that are locally maximally isolated from the nearest other primes. The differences between each lonely prime and the immediately preceding prime and following primes are both greater than the corresponding differences for all lonely primes earlier in the sequence.
 * @author Sean A. Irvine
 */
public class A087770 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mLeft = 0;
  private long mRight = 0;
  private long mP = 2;

  @Override
  public Z next() {
    if (mRight == 0) {
      mRight = 1;
      return Z.TWO;
    }
    while (true) {
      final long prev = mP;
      mP = mPrime.nextPrime(mP);
      if (mP - prev > mLeft) {
        final long next = mPrime.nextPrime(mP);
        if (next - mP > mRight) {
          mLeft = mP - prev;
          mRight = next - mP;
          return Z.valueOf(mP);
        }
      }
    }
  }
}

