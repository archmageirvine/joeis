package irvine.oeis.a022;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A022446 Fractal sequence of the dispersion of the composite numbers.
 * @author Sean A. Irvine
 */
public class A022446 extends CachedSequence {

  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A022446() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.add(1).intValueExact();
    final int pi = Functions.PRIME_PI.i(n);
    return n == 1 || mPrime.isPrime(n) ? Z.valueOf(pi + 1) : a(n - 2 - pi);
  }
}
