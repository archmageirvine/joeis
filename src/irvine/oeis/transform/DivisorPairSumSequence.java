package irvine.oeis.transform;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Sum a weight over pairs of divisors in increasing or nondecreasing order.
 * @author Gregory Morse
 */
public class DivisorPairSumSequence extends AbstractSequence {

  /** A contribution from one divisor pair. */
  @FunctionalInterface
  public interface Weight {
    /**
     * Compute the contribution.
     * @param n number being factored
     * @param x smaller divisor
     * @param y larger divisor
     * @return weight of this pair
     */
    Z weight(Z n, Z x, Z y);
  }

  private final int mStride;
  private final boolean mStrict;
  private final Weight mWeight;
  private Z mN = Z.ZERO;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param stride step between successive arguments, starting at this value
   * @param strict whether to exclude equal divisors
   * @param weight contribution of a divisor pair
   */
  public DivisorPairSumSequence(final int offset, final int stride, final boolean strict, final Weight weight) {
    super(offset);
    mStride = stride;
    mStrict = strict;
    mWeight = weight;
  }

  @Override
  public Z next() {
    mN = mN.add(mStride);
    final Z[] d = Jaguar.factor(mN).divisorsSorted();
    Z sum = Z.ZERO;
    for (int j = 0; j < d.length; ++j) {
      final int end = mStrict ? j : j + 1;
      for (int i = 0; i < end; ++i) {
        sum = sum.add(mWeight.weight(mN, d[i], d[j]));
      }
    }
    return sum;
  }
}
