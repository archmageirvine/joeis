package irvine.oeis.a007;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A007700 Numbers k such that k, 2*k+1, and 4*k+3 are all prime.
 * @author Sean A. Irvine
 */
public class A007700 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mP = 1;

  @Override
  public Z next() {
    while (true) {
      mP = mPrime.nextPrime(mP);
      if (mPrime.isPrime(4 * mP + 3) && mPrime.isPrime(2 * mP + 1)) {
        return Z.valueOf(mP);
      }
    }
  }
}
