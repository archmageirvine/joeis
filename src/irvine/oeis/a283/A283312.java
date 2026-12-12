package irvine.oeis.a283;

import irvine.factor.prime.Fast;
import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A283312 a(n) = smallest missing positive number, unless a(n-1) was a prime in which case a(n) = 2*a(n-1).
 * @author Gregory Morse
 */
public class A283312 extends LeastUnusedPositiveSequence {

  private final Fast mPrime = new Fast();
  private int mPrevious = 0;

  @Override
  protected int select() {
    // At a prime p, the least-unused rule has not reached 2*p yet.
    mPrevious = mPrime.isPrime(mPrevious) ? Math.multiplyExact(2, mPrevious) : leastUnused();
    return mPrevious;
  }
}
