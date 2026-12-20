package irvine.oeis.a339;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A339543 Beginnings of record-length chains of primes under iteration of A339541.
 * @author Georg Fischer
 */
public class A339543 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mP = 1;
  private long mRecord = -1;

  @Override
  public Z next() {
    if (mRecord < 0) {
      mRecord = 0;
      return Z.ONE;
    }
    while (true) {
      mP = mPrime.nextPrime(mP);
      long length = 1;
      for (long k = A339541.step(mP); mPrime.isPrime(k); k = A339541.step(k)) {
        ++length;
      }
      if (length > mRecord) {
        mRecord = length;
        return Z.valueOf(mP);
      }
    }
  }
}
