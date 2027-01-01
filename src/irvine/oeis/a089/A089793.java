package irvine.oeis.a089;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A089793 a(n) = the first prime in the earliest chain of 2n+1 consecutive primes whose sum is prime.
 * @author Gregory Morse
 */
public class A089793 extends Sequence0 {

  private final Fast mPrime = new Fast();
  private Z mLast = Z.TWO;
  private Z mSum = Z.TWO;

  @Override
  public Z next() {
    Z sum = mSum;
    Z first = Z.TWO;
    Z last = mLast;
    while (!mPrime.isPrime(sum)) {
      last = mPrime.nextPrime(last);
      sum = sum.subtract(first).add(last);
      first = mPrime.nextPrime(first);
    }
    for (int k = 0; k < 2; ++k) {
      mLast = mPrime.nextPrime(mLast);
      mSum = mSum.add(mLast);
    }
    return first;
  }
}
