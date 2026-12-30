package irvine.oeis.a276;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.a064.A064664;

/**
 * A276117 a(n) is the difference in A064413 between the index of p, the n-th prime, and the index of (p-1).
 * @author Gregory Morse
 */
public class A276117 extends A064664 {

  private final Fast mPrime = new Fast();
  private long mN = 1;
  private Z mPrev = super.next();

  @Override
  public Z next() {
    Z prev;
    do {
      prev = mPrev;
      mPrev = super.next();
    } while (!mPrime.isPrime(++mN));
    return mPrev.subtract(prev);
  }
}
