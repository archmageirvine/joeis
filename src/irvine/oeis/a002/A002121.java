package irvine.oeis.a002;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A002121 a(0) = 1, a(1) = 0, a(2) = -1; for n &gt;= 3, a(n) = - a(n-2) + Sum_{ primes p with 3 &lt;= p &lt;= n} a(n-p).
 * @author Sean A. Irvine
 */
public class A002121 extends CachedSequence {

  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A002121() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = n >= 2 ? a(n - 2).negate() : Z.ZERO;
    for (long p = 3; p <= n; p = mPrime.nextPrime(p)) {
      sum = sum.add(a(n - (int) p));
    }
    return sum;
  }
}
