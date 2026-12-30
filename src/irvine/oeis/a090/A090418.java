package irvine.oeis.a090;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A090418 Number of ways to write n in binary representation as a concatenation of primes.
 * @author Gregory Morse
 */
public class A090418 extends Sequence0 {

  private final Fast mPrime = new Fast();
  private long mN = -1;

  @Override
  public Z next() {
    final int len = Long.SIZE - Long.numberOfLeadingZeros(++mN);
    if (len == 0) {
      return Z.ZERO;
    }
    // Count decompositions of each prefix by appending one prime without leading zeros.
    final long[] ways = new long[len + 1];
    ways[0] = 1;
    for (int k = 0; k < len; ++k) {
      if (ways[k] != 0 && ((mN >>> (len - k - 1)) & 1) != 0) {
        long p = 0;
        for (int j = k + 1; j <= len; ++j) {
          p = 2 * p + ((mN >>> (len - j)) & 1);
          if (mPrime.isPrime(p)) {
            ways[j] += ways[k];
          }
        }
      }
    }
    return Z.valueOf(ways[len]);
  }
}
