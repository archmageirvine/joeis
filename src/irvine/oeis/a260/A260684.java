package irvine.oeis.a260;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A260684 Irregular triangular array read by rows.  Row n gives the primes in the prime factorization of n! that have exponent of 1.
 * @author Gregory Morse
 */
public class A260684 extends Sequence2 {

  private final Fast mPrime = new Fast();
  private long mN = 1;
  private long mP = 1;

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    if (mP > mN) {
      // Exponent one is equivalent to being in (n / 2, n].
      mP = mPrime.nextPrime(++mN / 2);
    }
    return Z.valueOf(mP);
  }
}
