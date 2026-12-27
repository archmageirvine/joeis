package irvine.oeis.a305;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A305866 a(n) is the number of primes that are equal to prime(n)+q+1, where prime(n) is the n-th prime number, q is a prime less than or equal to prime(n).
 * @author Gregory Morse
 */
public class A305866 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mP = 1;

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    long count = 0;
    for (long q = 2; q <= mP; q = mPrime.nextPrime(q)) {
      if (mPrime.isPrime(mP + q + 1)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
