package irvine.oeis.a175;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A175851 a(n) = 1 for noncomposite n, a(n) = n - previousprime(n) + 1 for composite n.
 * @author Gregory Morse
 */
public class A175851 extends Sequence1 {

  private final Fast mPrimes = new Fast();
  private Z mN = Z.ZERO;
  private Z mPrevious = Z.ONE;
  private Z mNext = Z.TWO;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.equals(mNext)) {
      mPrevious = mNext;
      mNext = mPrimes.nextPrime(mNext);
    }
    return mN.subtract(mPrevious).add(1);
  }
}
