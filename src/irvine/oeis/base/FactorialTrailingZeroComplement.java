package irvine.oeis.base;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;

/**
 * Numbers that do not occur as the number of trailing zeros in a factorial.
 * @author Gregory Morse
 */
public class FactorialTrailingZeroComplement extends ComplementSequence {

  /**
   * Construct the sequence.
   * @param base radix
   */
  protected FactorialTrailingZeroComplement(final int base) {
    super(trailingZeros(base));
  }

  private static Sequence trailingZeros(final int base) {
    final FactorSequence factors = Jaguar.factor(base);
    final Z[] primes = factors.toZArray();
    return new LambdaSequence(n -> {
      long zeros = Long.MAX_VALUE;
      for (final Z p : primes) {
        final long prime = p.longValueExact();
        long valuation = 0;
        long m = n;
        while ((m /= prime) != 0) {
          valuation += m;
        }
        zeros = Math.min(zeros, valuation / factors.getExponent(p));
      }
      return Z.valueOf(zeros);
    });
  }
}
