package irvine.oeis.transform;

import java.util.function.Function;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Evaluate a function of the prime factorization of n or n!.
 * @author Gregory Morse
 */
public class FactorizationStatistic extends AbstractSequence {

  private final FactorSequence mFactorial;
  private final Function<FactorSequence, Z> mStatistic;
  private long mN;

  /**
   * Construct the sequence.
   * @param factorial accumulate the factorization of n! starting at 0, otherwise use n starting at 1
   * @param statistic function on the factorization
   */
  protected FactorizationStatistic(final boolean factorial, final Function<FactorSequence, Z> statistic) {
    super(factorial ? 0 : 1);
    mFactorial = factorial ? new FactorSequence() : null;
    mStatistic = statistic;
    mN = getOffset();
  }

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(Math.max(1, mN++));
    return mStatistic.apply(mFactorial == null ? fs : mFactorial.merge(fs));
  }
}
