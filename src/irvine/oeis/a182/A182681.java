package irvine.oeis.a182;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A182681 a(n) is the smallest n-digit number with exactly 11 divisors, a(n) = 0 if no such number exists.
 * @author Gregory Morse
 */
public class A182681 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mLow = Z.ONE;

  @Override
  public Z next() {
    final Z root = mLow.subtract(1).root(10);
    final Z value = mPrime.nextPrime(root).pow(10);
    mLow = mLow.multiply(10);
    return value.compareTo(mLow) < 0 ? value : Z.ZERO;
  }
}
