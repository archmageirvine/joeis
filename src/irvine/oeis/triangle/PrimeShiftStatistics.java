package irvine.oeis.triangle;

import java.util.function.Function;
import java.util.function.UnaryOperator;

import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;

/**
 * Reusable statistics on the factorizations in prime-shift arrays.
 * @author Gregory Morse
 */
public final class PrimeShiftStatistics {

  private static final PrimeShiftFactors SHIFT = new PrimeShiftFactors(false);

  private PrimeShiftStatistics() {
  }

  /**
   * Compose an arithmetic sequence with the represented integer.
   * @param sequence arithmetic sequence
   * @return the corresponding statistic
   */
  public static Function<FactorSequence, Z> of(final DirectSequence sequence) {
    return f -> sequence.a(f.product());
  }

  /**
   * Compose an arithmetic sequence, followed by another map, with the represented integer.
   * @param sequence arithmetic sequence
   * @param transform map applied to its value
   * @return the corresponding statistic
   */
  public static Function<FactorSequence, Z> of(final DirectSequence sequence, final UnaryOperator<Z> transform) {
    return f -> transform.apply(sequence.a(f.product()));
  }

  /**
   * The abundance ratio.
   * @param factors factorization of n
   * @return sigma(n)/n
   */
  public static Q abundancy(final FactorSequence factors) {
    return new Q(factors.sigma(), factors.product());
  }

  /**
   * The next value down the same column in the ordinary prime-shift array.
   * @param factors factorization of the current value
   * @return integer represented by the next factorization
   */
  public static Z nextShift(final FactorSequence factors) {
    return SHIFT.shift(factors, 1).product();
  }

  /**
   * Determine the two-adic valuation of the sum of divisors.
   * @param factors factorization of n
   * @return the exponent of 2 in sigma(n)
   */
  public static Z sigmaValuation(final FactorSequence factors) {
    return Z.valueOf(factors.sigma().getLowestSetBit());
  }

  /**
   * Sum of proper divisors other than the squarefree part.
   * @param factors factorization of n
   * @return sigma(n)-n-core(n)
   */
  public static Z properWithoutCore(final FactorSequence factors) {
    return factors.sigma().subtract(factors.product()).subtract(factors.core());
  }

  /**
   * Product of the nonsquarefree difference and its shifted complementary divisor statistic.
   * @param factors factorization of n
   * @return the A388978 statistic
   */
  public static Z leftCrossProduct(final FactorSequence factors) {
    return factors.product().subtract(factors.core()).multiply(properWithoutCore(SHIFT.shift(factors, 1)));
  }

  /**
   * Product of the complementary divisor statistic and the shifted nonsquarefree difference.
   * @param factors factorization of n
   * @return the A388979 statistic
   */
  public static Z rightCrossProduct(final FactorSequence factors) {
    final FactorSequence shifted = SHIFT.shift(factors, 1);
    return properWithoutCore(factors).multiply(shifted.product().subtract(shifted.core()));
  }
}
