package irvine.oeis.a023;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A023360 Number of compositions of n into prime parts.
 * @author Sean A. Irvine
 */
public class A023360 extends CachedSequence {

  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A023360() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int p = 2; p <= n; p = (int) mPrime.nextPrime(p)) {
      sum = sum.add(a(n - p));
    }
    return sum;
  }
}
