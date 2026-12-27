package irvine.oeis.a350;

import irvine.factor.prime.Fast;
import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A350863 Primes p such that p and p+6 are consecutive primes, and p+36 and p+42 are consecutive primes.
 * @author Gregory Morse
 */
public class A350863 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private final Fast mPrime = new Fast();
  private long mP = mPrimes.nextPrime();

  @Override
  public Z next() {
    while (true) {
      final long p = mP;
      mP = mPrimes.nextPrime();
      if (mP - p == 6 && mPrime.isPrime(p + 36) && mPrime.nextPrime(p + 36) == p + 42) {
        return Z.valueOf(p);
      }
    }
  }
}
