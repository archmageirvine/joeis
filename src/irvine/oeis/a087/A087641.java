package irvine.oeis.a087;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicLongArray;

/**
 * A087641 Start of the first sequence of exactly n consecutive pairs of twin primes.
 * @author Sean A. Irvine
 */
public class A087641 extends Sequence1 {

  private final DynamicLongArray mFirsts = new DynamicLongArray();
  private int mN = 0;
  private long mP = 3;
  private final Fast mPrime = new Fast();

  private int len(long p) {
    int len = 0;
    final long q = mPrime.prevPrime(p);
    if (!mPrime.isPrime(q - 2)) {
      while (mPrime.isPrime(p + 2)) {
        ++len;
        p = mPrime.nextPrime(p + 2);
      }
    }
    return len;
  }

  @Override
  public Z next() {
    ++mN;
    while (mFirsts.get(mN) == 0) {
      mP = mPrime.nextPrime(mP);
      final int len = len(mP);
      if (mFirsts.get(len) == 0) {
        mFirsts.set(len, mP);
      }
    }
    return Z.valueOf(mFirsts.get(mN));
  }
}

