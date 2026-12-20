package irvine.oeis.a059;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A059974 a(n)=a(p)+a(q) where p and q are the two primes less than n and closest to n; with a(1)=1, a(2)=1, a(3) = 1.
 * @author Sean A. Irvine
 */
public class A059974 extends CachedSequence {

  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A059974() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 3) {
      return Z.ONE;
    }
    final int p = (int) mPrime.prevPrime(n);
    return a(p).add(a((int) mPrime.prevPrime(p)));
  }
}
