package irvine.oeis.a002;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A002124 Number of compositions of n into a sum of odd primes.
 * @author Sean A. Irvine
 */
public class A002124 extends CachedSequence {

  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A002124() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (long p = 3; p <= n; p = mPrime.nextPrime(p)) {
      sum = sum.add(a(n - (int) p));
    }
    return sum;
  }
}
