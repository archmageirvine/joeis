package irvine.oeis.a263;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A263674 Double interprimes: a(n) = (q+r)/2 = (p+s)/2 with p&lt;q&lt;r&lt;s consecutive primes.
 * @author Gregory Morse
 */
public class A263674 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mP = Z.TWO;
  private Z mQ = Z.THREE;
  private Z mR = Z.FIVE;

  @Override
  public Z next() {
    while (true) {
      final Z p = mP;
      mP = mQ;
      mQ = mR;
      mR = mPrime.nextPrime(mR);
      if (mP.subtract(p).equals(mR.subtract(mQ))) {
        return mP.add(mQ).divide2();
      }
    }
  }
}
