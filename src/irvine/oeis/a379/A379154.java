package irvine.oeis.a379;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001597;

/**
 * A379154 Prime numbers p such that the interval from p to the next prime number contains a unique perfect power.
 * @author Gregory Morse
 */
public class A379154 extends Sequence1 {

  private final A001597 mPowers = new A001597();
  private final Fast mPrimes = new Fast();
  private Z mCurrent = mPowers.next();
  private Z mNext = mPowers.next();

  @Override
  public Z next() {
    while (true) {
      final Z prev = mCurrent;
      mCurrent = mNext;
      mNext = mPowers.next();
      final Z p = mPrimes.prevPrime(mCurrent);
      if (p.compareTo(prev) > 0 && mPrimes.nextPrime(mCurrent).compareTo(mNext) < 0) {
        return p;
      }
    }
  }
}
