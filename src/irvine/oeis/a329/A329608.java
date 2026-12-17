package irvine.oeis.a329;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A329608 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = A329605(n) for all other n, except for odd primes p, f(p) = 0.
 * @author Gregory Morse
 */
public class A329608 extends RestrictedGrowthTransformSequence {

  private static Z key(final long n) {
    if (n > 2 && Z.valueOf(n).isPrime()) {
      return Z.ZERO;
    }
    // Count divisors of the product of primorials without building it.
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    Z count = Z.ONE;
    int exponent = 0;
    for (int k = primes.length - 1; k >= 0; --k) {
      exponent += fs.getExponent(primes[k]);
      final long width = Functions.PRIME_PI.l(primes[k]) - (k == 0 ? 0 : Functions.PRIME_PI.l(primes[k - 1]));
      count = count.multiply(Z.valueOf(exponent + 1).pow(width));
    }
    return count;
  }

  /** Construct the sequence. */
  public A329608() {
    super(1, new LambdaSequence(1, A329608::key));
  }
}
