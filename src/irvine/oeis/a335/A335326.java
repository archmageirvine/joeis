package irvine.oeis.a335;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.a001.A001567;

/**
 * A335326 Lesser of 2 consecutive Fermat pseudoprimes to base 2 with no prime numbers in between them.
 * @author Georg Fischer
 */
public class A335326 extends A001567 {

  private final Fast mPrime = new Fast();
  private Z mPrev = super.next();

  @Override
  public Z next() {
    while (true) {
      final Z prev = mPrev;
      mPrev = super.next();
      if (mPrime.nextPrime(prev).compareTo(mPrev) > 0) {
        return prev;
      }
    }
  }
}
