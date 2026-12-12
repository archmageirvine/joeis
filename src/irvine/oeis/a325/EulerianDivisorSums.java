package irvine.oeis.a325;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Direct divisor-sum evaluations for transforms of the Euler candidates.
 * @author Gregory Morse
 */
public final class EulerianDivisorSums {

  private EulerianDivisorSums() {
  }

  private static Z average(final FactorSequence factors) {
    Z squarefree = Z.ONE;
    for (final Z p : factors.toZArray()) {
      squarefree = squarefree.multiply(p.add(1));
    }
    return squarefree.add(factors.unitarySigma()).divide2();
  }

  /**
   * Subtract the sum of the nonunitary divisors from n.
   * @param n integer
   * @return the complement
   */
  public static Z nonunitaryComplement(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    return n.subtract(fs.sigma()).add(fs.unitarySigma());
  }

  /**
   * Average the unitary and squarefree sums, less n.
   * @param n integer
   * @return the excess
   */
  public static Z averageExcess(final Z n) {
    return average(Jaguar.factor(n)).subtract(n);
  }

  /**
   * Subtract the average of the nonunitary and nonsquarefree divisor sums from n.
   * @param n integer
   * @return the complement
   */
  public static Z averageComplement(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    return n.subtract(fs.sigma()).add(average(fs));
  }
}
