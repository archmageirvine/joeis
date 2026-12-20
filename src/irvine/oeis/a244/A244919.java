package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A244919 For odd prime p, largest k such that binomial(2p-1, p-1) is congruent to 1 modulo p^k.
 * @author Georg Fischer
 */
public class A244919 extends LambdaSequence {

  /**
   * Compute the exponent for a given prime.
   * @param p prime
   * @return largest exponent in the congruence
   */
  public static Z exponent(final long p) {
    if (p > 2 && p <= Short.MAX_VALUE) {
      // Pair the factors for k and p-k to get 1 + 2p^2/(k*(p-k)).
      // Modulo p^4 only the linear terms survive. Accumulate their
      // reciprocal sum as a fraction modulo p^2, without inversions.
      final long square = p * p;
      long num = 0;
      long den = 1;
      for (long k = 1; k <= p / 2; ++k) {
        final long d = k * (p - k);
        num = (num * d + den) % square;
        den = den * d % square;
      }
      if (num != 0) {
        return num % p == 0 ? Z.THREE : Z.TWO;
      }
    }
    final Z prime = Z.valueOf(p);
    // Include a guard digit beyond the Wolstenholme prime test.
    for (Z mod = prime.pow(5); ; mod = mod.multiply(prime)) {
      final Z r = Binomial.binomial(prime.multiply2().subtract(1), prime.subtract(1), mod).subtract(1);
      if (!r.isZero()) {
        return Functions.VALUATION.z(r, prime);
      }
    }
  }

  /** Construct the sequence. */
  public A244919() {
    super(2, n -> exponent(Functions.PRIME.l(n)));
  }
}
