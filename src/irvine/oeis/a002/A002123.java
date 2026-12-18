package irvine.oeis.a002;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A002123 a(1) = 0, a(2) = 0; for n &gt; 2, a(n) - a(n-3) - a(n-5) - ... - a(n-p) = n if n is prime, otherwise = 0, where p = largest prime &lt; n.
 * @author Sean A. Irvine
 */
public class A002123 extends CachedSequence {

  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A002123() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.ZERO;
    }
    Z sum = mPrime.isPrime(n) ? Z.valueOf(n) : Z.ZERO;
    for (long p = 3; p < n; p = mPrime.nextPrime(p)) {
      sum = sum.subtract(a(n - p));
    }
    return sum;
  }
}
