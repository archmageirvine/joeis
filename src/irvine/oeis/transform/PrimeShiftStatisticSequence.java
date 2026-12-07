package irvine.oeis.transform;

import java.util.function.BiFunction;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A statistic of a factorization and its prime shift.
 * @author Gregory Morse
 */
public class PrimeShiftStatisticSequence extends Sequence1 implements DirectSequence {

  private final PrimeShiftFactors mOrder;
  private final int mSteps;
  private final BiFunction<FactorSequence, FactorSequence, Z> mStatistic;
  private Z mN = Z.ZERO;

  /**
   * Construct the sequence with one forward step in the alternating prime order.
   * @param statistic a function of the input and shifted factorizations
   */
  protected PrimeShiftStatisticSequence(final BiFunction<FactorSequence, FactorSequence, Z> statistic) {
    this(new PrimeShiftFactors(true), 1, statistic);
  }

  /**
   * Construct the sequence with the given prime order and shift.
   * @param order the prime-shift rule
   * @param steps the number of steps to advance
   * @param statistic a function of the input and shifted factorizations
   */
  protected PrimeShiftStatisticSequence(final PrimeShiftFactors order, final int steps, final BiFunction<FactorSequence, FactorSequence, Z> statistic) {
    mOrder = order;
    mSteps = steps;
    mStatistic = statistic;
  }

  @Override
  public Z a(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    return mStatistic.apply(fs, mOrder.shift(fs, mSteps));
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
