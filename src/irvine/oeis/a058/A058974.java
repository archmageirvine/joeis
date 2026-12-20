package irvine.oeis.a058;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A058974 a(n) = 0 if n = 1 or a prime, otherwise a(n) = s + a(s) iterated until no change occurs, where s (A008472) is sum of distinct primes dividing n.
 * @author Sean A. Irvine
 */
public class A058974 extends CachedSequence {

  private final Fast mPrime = new Fast();

  private Z sumDistrinctPrimeFactors(final int n) {
    return Functions.SUM.z(Jaguar.factor(n).toZArray());
  }

  /** Construct the sequence. */
  public A058974() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1 || mPrime.isPrime(n)) {
      return Z.ZERO;
    }
    final Z sopfr = sumDistrinctPrimeFactors(n);
    return sopfr.add(a(sopfr.intValueExact()));
  }
}
