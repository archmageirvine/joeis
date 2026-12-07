package irvine.oeis.transform;

import java.util.function.UnaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.FactorUtils;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005940;

/**
 * Coordinate maps for permutations made from the ordinary prime-shift array.
 * @author Gregory Morse
 */
public final class PrimeShiftPermutations {

  private static final DirectSequence DOUDNA = new A005940();
  private static final PrimeShiftFactors SHIFT = new PrimeShiftFactors(false);

  private static final class Coordinates {

    private final Z mRow;
    private final Z mColumn;

    Coordinates(final Z row, final Z column) {
      mRow = row;
      mColumn = column;
    }
  }

  private PrimeShiftPermutations() {
  }

  private static Z shifted(final Z n, final int r) {
    return SHIFT.shift(Jaguar.factor(n), r).product();
  }

  private static Coordinates locate(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    final Z row = Functions.PRIME_PI.z(primes[0]).subtract(1);
    final Z normalized = row.isZero() ? n : FactorUtils.iterate(fs, Z.ONE,
      (v, p, e) -> v.multiply(Functions.PRIME.z(Functions.PRIME_PI.z(p).subtract(row)).pow(e)));
    return new Coordinates(row, normalized.divide2());
  }

  /**
   * Invert the prime-shift array, with its first value extended to 1.
   * @param n a value of the array
   * @return its index
   */
  public static Z inverse(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final Coordinates cell = locate(n);
    final Z d = cell.mRow.add(cell.mColumn).subtract(1);
    return d.multiply(d.add(1)).divide2().add(cell.mRow).add(2);
  }

  /**
   * Apply the inverse prime-shift array to a Doudna term.
   * @param n input
   * @return A253552(n)
   */
  public static Z viaDoudna(final Z n) {
    return inverse(DOUDNA.a(n.add(1))).subtract(1);
  }

  /**
   * Use the two-adic valuation as the row and the odd part as the column.
   * @param n input
   * @return A246676(n)
   */
  public static Z byValuation(final Z n) {
    final int r = n.getLowestSetBit();
    return shifted(n.shiftRight(r).add(1), r).subtract(1);
  }

  private static Z extendOdd(final Z n, final UnaryOperator<Z> evenRule) {
    Z m = n;
    int oddSteps = 0;
    while (m.testBit(0) && !m.isOne()) {
      ++oddSteps;
      m = m.divide2();
    }
    final Z value = m.isOne() ? Z.ONE : evenRule.apply(m.divide2());
    return value.add(1).shiftLeft(oddSteps).subtract(1);
  }

  /**
   * Odd steps double and add 1; even steps use the prime-shift coordinates.
   * @param n input
   * @return A246677(n)
   */
  public static Z inverseOnEven(final Z n) {
    return extendOdd(n, m -> {
      final Coordinates cell = locate(m.multiply2().add(1));
      return cell.mColumn.multiply2().subtract(1).shiftLeft(cell.mRow.intValueExact());
    });
  }

  /**
   * Odd steps double and add 1; even steps advance one extra prime.
   * @param n input
   * @return A246678(n)
   */
  public static Z shiftOnEven(final Z n) {
    return extendOdd(n, m -> {
      final int r = m.getLowestSetBit();
      return shifted(m.shiftRight(r).add(1), r + 1).subtract(1);
    });
  }

  /**
   * Recur on the first-column coordinate of n+1.
   * @param n input
   * @return A246683(n)
   */
  public static Z inverseCaves(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final Coordinates cell = locate(n.add(1));
    return inverseCaves(cell.mColumn).multiply2().subtract(1).shiftLeft(cell.mRow.intValueExact());
  }

  /**
   * Recur on the rank of the odd part, then shift primes by the valuation.
   * @param n input
   * @return A246684(n)
   */
  public static Z shiftCaves(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final int r = n.getLowestSetBit();
    return shifted(shiftCaves(n.shiftRight(r).add(1).divide2()).multiply2(), r).subtract(1);
  }
}
