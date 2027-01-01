package irvine.oeis.a230;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A230260 Number of decompositions of 2n into unordered sums of two primes with an even sum of Hamming weights.
 * @author Gregory Morse
 */
public class A230260 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (long p = 2; p <= mN; p = mPrime.nextPrime(p)) {
      final long q = 2 * mN - p;
      if (((Long.bitCount(p) + Long.bitCount(q)) & 1) == 0 && mPrime.isPrime(q)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
