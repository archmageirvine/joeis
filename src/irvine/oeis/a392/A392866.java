package irvine.oeis.a392;

import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimorialFactors;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A392866 a(n) = A276086(n) mod A117366(A276086(n)), where A117366 gives the smallest prime greater than the largest prime dividing n, and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A392866 extends LambdaSequence {

  /** Construct the sequence. */
  public A392866() {
    super(0, A392866::compute);
  }

  private static Z compute(final long n) {
    final FactorSequence fs = PrimorialFactors.fromDigits(Z.valueOf(n));
    final Z[] primes = fs.toZArray();
    if (primes.length == 0) {
      return Z.ONE;
    }
    final Z modulus = Functions.NEXT_PRIME.z(primes[primes.length - 1]);
    Z result = Z.ONE;
    for (final Z p : primes) {
      result = result.multiply(p.modPow(fs.getExponent(p), modulus)).mod(modulus);
    }
    return result;
  }
}
