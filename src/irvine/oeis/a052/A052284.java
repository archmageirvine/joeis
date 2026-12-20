package irvine.oeis.a052;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A052284 Number of compositions of n into nonprime numbers.
 * @author Sean A. Irvine
 */
public class A052284 extends CachedSequence {

  // After Alois P. Heinz

  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A052284() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      if (!mPrime.isPrime(j)) {
        sum = sum.add(a(n - j));
      }
    }
    return sum;
  }
}
