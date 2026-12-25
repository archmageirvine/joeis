package irvine.oeis.recur;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Count ordered factorizations by distributing prime powers among nontrivial factors.
 * @author Gregory Morse
 */
public final class OrderedFactorizationCount {

  private OrderedFactorizationCount() {
  }

  /**
   * Return the number of ordered factorizations with factors greater than one.
   * @param n positive integer
   * @return count including the empty factorization at one
   */
  public static Z count(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    final int max = Math.toIntExact(fs.bigOmega());
    final Z[] exact = new Z[max + 1];
    exact[0] = max == 0 ? Z.ONE : Z.ZERO;
    Z total = exact[0];
    for (int k = 1; k <= max; ++k) {
      Z weak = Z.ONE;
      for (final Z p : primes) {
        final int exponent = fs.getExponent(p);
        weak = weak.multiply(Binomial.binomial(k - 1L + exponent, exponent));
      }
      for (int j = 0; j < k; ++j) {
        weak = weak.subtract(Binomial.binomial(k, j).multiply(exact[j]));
      }
      exact[k] = weak;
      total = total.add(weak);
    }
    return total;
  }
}
