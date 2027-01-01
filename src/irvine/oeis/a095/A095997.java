package irvine.oeis.a095;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095997 Number of divisors of n! that are coprime to n.
 * @author Gregory Morse
 */
public class A095997 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN;

  @Override
  public Z next() {
    ++mN;
    Z count = Z.ONE;
    for (long p = 2; p < mN; p = mPrime.nextPrime(p)) {
      if (mN % p != 0) {
        long exponent = 0;
        for (long k = mN / p; k > 0; k /= p) {
          exponent += k;
        }
        count = count.multiply(exponent + 1);
      }
    }
    return count;
  }
}
