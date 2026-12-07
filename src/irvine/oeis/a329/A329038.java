package irvine.oeis.a329;

import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimorialFactors;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329038 a(n) = A246277(A276086(n)).
 * @author Gregory Morse
 */
public class A329038 extends LambdaSequence {

  /** Construct the sequence. */
  public A329038() {
    super(0, A329038::compute);
  }

  private static Z compute(final long n) {
    final FactorSequence fs = PrimorialFactors.fromDigits(Z.valueOf(n));
    final Z[] primes = fs.toZArray();
    if (primes.length == 0) {
      return Z.ZERO;
    }
    final Z origin = Functions.PRIME_PI.z(primes[0]);
    Z result = Z.ONE;
    for (final Z p : primes) {
      final Z rank = Functions.PRIME_PI.z(p).subtract(origin).add(1);
      final int exponent = fs.getExponent(p) - (p.equals(primes[0]) ? 1 : 0);
      result = result.multiply(Functions.PRIME.z(rank).pow(exponent));
    }
    return result;
  }
}
