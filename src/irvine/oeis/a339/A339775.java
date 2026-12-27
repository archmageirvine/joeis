package irvine.oeis.a339;

import irvine.factor.prime.Fast;
import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A339775 Primes p such that (p+nextprime(p))/6 is prime and 6*p is the sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A339775 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private final Fast mPrime = new Fast();
  private long mP = mPrimes.nextPrime();

  @Override
  public Z next() {
    while (true) {
      final long p = mP;
      mP = mPrimes.nextPrime();
      final long sum = Math.addExact(p, mP);
      if (sum % 6 == 0 && mPrime.isPrime(sum / 6)) {
        final long q = mPrime.prevPrime(Math.multiplyExact(3, p));
        if (Math.addExact(q, mPrime.nextPrime(q)) == Math.multiplyExact(6, p)) {
          return Z.valueOf(p);
        }
      }
    }
  }
}
