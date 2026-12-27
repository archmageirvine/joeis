package irvine.oeis.a182;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A182673 a(n) = the smallest n-digit number with exactly 7 divisors, a(n) = 0 if no such number exists.
 * @author Gregory Morse
 */
public class A182673 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mLow = Z.ONE;

  @Override
  public Z next() {
    final Z root = mLow.subtract(1).root(6);
    final Z value = mPrime.nextPrime(root).pow(6);
    mLow = mLow.multiply(10);
    return value.compareTo(mLow) < 0 ? value : Z.ZERO;
  }
}
