package irvine.oeis.transform;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Extremal divisors formed from half of the prime factors, with multiplicity.
 * @author Gregory Morse
 */
public class HalfPrimeFactors extends LambdaSequence {

  /**
   * Construct the extremal divisor sequence.
   * @param offset first sequence index
   * @param largest choose the largest rather than the smallest factors
   * @param roundUp round the number of factors up if it is odd
   */
  protected HalfPrimeFactors(final int offset, final boolean largest, final boolean roundUp) {
    super(offset, n -> divisor(n, largest, roundUp));
  }

  private static Z divisor(final long n, final boolean largest, final boolean roundUp) {
    final var factorization = Jaguar.factor(n);
    final long total = factorization.bigOmega();
    if (!roundUp && (total & 1) != 0) {
      return Z.ONE;
    }
    long remaining = (total + 1) / 2;
    final Z[] primes = factorization.toZArray();
    Z result = Z.ONE;
    for (int j = 0; j < primes.length && remaining > 0; ++j) {
      final Z p = primes[largest ? primes.length - 1 - j : j];
      final long e = Math.min(remaining, factorization.getExponent(p));
      result = result.multiply(p.pow(e));
      remaining -= e;
    }
    return result;
  }
}
