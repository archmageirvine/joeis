package irvine.oeis.a061;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A061373 "Natural" logarithm, defined inductively by a(1)=1, a(p) = 1 + a(p-1) if p is prime and a(n*m) = a(n) + a(m) if n, m&gt;1.
 * @author Sean A. Irvine
 */
public class A061373 extends CachedSequence {

  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A061373() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    if (mPrime.isPrime(n)) {
      return a(n - 1).add(1);
    }
    for (int k = 2; true; ++k) {
      if (n % k == 0) {
        return a(k).add(a(n / k));
      }
    }
  }
}
