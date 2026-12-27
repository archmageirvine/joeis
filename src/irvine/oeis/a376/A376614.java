package irvine.oeis.a376;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A376614 a(n) is the least n-gonal number that is an interprime, i.e. the average of two consecutive primes.
 * @author Gregory Morse
 */
public class A376614 extends AbstractSequence {

  private final Fast mPrime = new Fast();
  private long mN = 2;

  /** Construct the sequence. */
  public A376614() {
    super(3);
  }

  @Override
  public Z next() {
    ++mN;
    long t = 1;
    for (long d = mN - 1; ; d += mN - 2) {
      t = Math.addExact(t, d);
      if (!mPrime.isPrime(t) && t - mPrime.prevPrime(t) == mPrime.nextPrime(t) - t) {
        return Z.valueOf(t);
      }
    }
  }
}
