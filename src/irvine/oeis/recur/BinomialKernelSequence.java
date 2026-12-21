package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.function.BiFunction;
import java.util.function.LongBinaryOperator;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Convolution recurrences with variable binomial coefficients and weights.
 * @author Gregory Morse
 */
public class BinomialKernelSequence extends Sequence0 {

  private final ArrayList<Z> mValues = new ArrayList<>();
  private final LongBinaryOperator mTop;
  private final LongBinaryOperator mBottom;
  private final BiFunction<Long, Long, Z> mWeight;

  /**
   * Construct the sequence, with initial value 1.
   * @param top upper binomial index as a function of n and k
   * @param bottom lower binomial index as a function of n and k
   * @param weight multiplier for the coefficient of a(n-k)
   */
  protected BinomialKernelSequence(final LongBinaryOperator top, final LongBinaryOperator bottom, final BiFunction<Long, Long, Z> weight) {
    mTop = top;
    mBottom = bottom;
    mWeight = weight;
  }

  @Override
  public Z next() {
    final int n = mValues.size();
    Z value = Z.ZERO;
    if (n == 0) {
      value = Z.ONE;
    } else {
      for (int k = 1; k <= n; ++k) {
        final Z binomial = Binomial.binomial(mTop.applyAsLong(n, k), mBottom.applyAsLong(n, k));
        if (!binomial.isZero()) {
          value = value.add(binomial.multiply(mWeight.apply((long) n, (long) k)).multiply(mValues.get(n - k)));
        }
      }
    }
    mValues.add(value);
    return value;
  }
}
