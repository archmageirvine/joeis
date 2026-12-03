package irvine.oeis.triangle;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntFunction;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;

/**
 * An antidiagonal array of statistics of shifted prime factorizations.
 * @author Gregory Morse
 */
public class PrimeShiftArray extends LambdaArray {

  private final BiFunction<Integer, Integer, Z> mEntry;

  /**
   * Construct the array with initial row 2, 4, 6, ....
   * @param offset sequence offset
   * @param statistic function of the shifted factorizations
   */
  protected PrimeShiftArray(final int offset, final Function<FactorSequence, Z> statistic) {
    this(offset, false, statistic);
  }

  /**
   * Construct the array or its transpose.
   * @param offset sequence offset
   * @param transpose whether to exchange the two coordinates
   * @param statistic function of the shifted factorizations
   */
  protected PrimeShiftArray(final int offset, final boolean transpose, final Function<FactorSequence, Z> statistic) {
    this(offset, transpose, k -> Z.valueOf(2 * (k + 1L)), new PrimeShiftFactors(false), statistic);
  }

  /**
   * Construct the array with a specified initial row and prime order.
   * @param offset sequence offset
   * @param transpose whether to exchange the two coordinates
   * @param seed initial row, indexed from zero
   * @param shifter rule for shifting prime factors
   * @param statistic function of the shifted factorizations
   */
  protected PrimeShiftArray(final int offset, final boolean transpose, final IntFunction<Z> seed,
                            final PrimeShiftFactors shifter, final Function<FactorSequence, Z> statistic) {
    this(offset, (n, k) -> statistic.apply(shifter.shift(Jaguar.factor(seed.apply((transpose ? n : k) - 1)), (transpose ? k : n) - 1)));
  }

  private PrimeShiftArray(final int offset, final BiFunction<Integer, Integer, Z> entry) {
    super(offset, 1, 1, -1, entry);
    mEntry = entry;
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 1 || k < 1 ? Z.ZERO : mEntry.apply(Math.toIntExact(n), Math.toIntExact(k));
  }
}
