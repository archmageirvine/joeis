package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * Logarithmic sums of exponentials formed from every d-th coefficient.
 * @author Gregory Morse
 */
public class ExponentialSections extends MemorySequence {

  private final List<LogDerivativeTransform> mSections = new ArrayList<>();
  private final IntFunction<Z> mSource;

  /**
   * Construct the series with specified logarithmic coefficients.
   * @param source coefficient function
   */
  protected ExponentialSections(final IntFunction<Z> source) {
    super(1);
    mSource = source;
  }

  /**
   * Construct the series using a multiple of its own coefficients.
   * @param scale multiplier
   */
  protected ExponentialSections(final int scale) {
    super(1);
    mSource = k -> a(k).multiply(scale);
  }

  @Override
  protected Z computeNext() {
    final int n = size() + 1;
    // The roots-of-unity product retains the terms of log A at multiples
    // of n, cancelling the n in the denominator of each retained term.
    mSections.add(new LogDerivativeTransform(new Sequence1() {
      private int mK = 0;

      @Override
      public Z next() {
        mK += n;
        return mSource.apply(mK);
      }
    }));
    Z sum = Z.ZERO;
    for (final Z div : Jaguar.factor(n).divisors()) {
      final int d = div.intValue();
      // The d-th section advances only on multiples of d.
      sum = sum.add(mSections.get(d - 1).next().multiply(n / d));
    }
    return sum;
  }
}
