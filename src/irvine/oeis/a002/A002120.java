package irvine.oeis.a002;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A002120 a(1) = 0, a(2) = -2; for n &gt; 2, a(n) + a(n-2) - a(n-3) - a(n-5) - ... - a(n-p) = (-1)^(n+1)*n if n is prime, otherwise = 0, where p = largest prime &lt; n.
 * @author Sean A. Irvine
 */
public class A002120 extends CachedSequence {

  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A002120() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return n == 2 ? Z.valueOf(-2) : Z.ZERO;
    }
    Z sum = (mPrime.isPrime(n) ? Z.valueOf(n) : Z.ZERO).subtract(a(n - 2));
    for (long p = 3; p < n; p = mPrime.nextPrime(p)) {
      sum = sum.add(a(n - p));
    }
    return sum;
  }
}
