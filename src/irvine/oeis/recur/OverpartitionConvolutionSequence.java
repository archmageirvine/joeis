package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.function.IntToLongFunction;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficients of an overpartition generating function times a power series.
 * @author Gregory Morse
 */
public class OverpartitionConvolutionSequence extends AbstractSequence {

  private final ArrayList<Z> mCounts = new ArrayList<>();
  private final ArrayList<Long> mWeights = new ArrayList<>();
  private final int mStride;
  private final IntToLongFunction mWeight;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param stride exponent spacing in the multiplying series
   * @param weight coefficients of the multiplying series
   */
  protected OverpartitionConvolutionSequence(final int offset, final int stride, final IntToLongFunction weight) {
    super(offset);
    mN = offset - 1;
    mStride = stride;
    mWeight = weight;
    mCounts.add(Z.ONE);
  }

  private void appendCount() {
    final int n = mCounts.size();
    Z count = Z.ZERO;
    // The reciprocal of the overpartition series is 1 + 2*Sum((-x)^(k*k), k>=1).
    for (int k = 1; k <= n / k; ++k) {
      final Z value = mCounts.get(n - k * k);
      count = (k & 1) == 1 ? count.add(value) : count.subtract(value);
    }
    mCounts.add(count.multiply2());
  }

  @Override
  public Z next() {
    ++mN;
    while (mCounts.size() <= mN) {
      appendCount();
    }
    while (mWeights.size() <= mN / mStride) {
      mWeights.add(mWeight.applyAsLong(mWeights.size()));
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < mWeights.size(); ++k) {
      final long w = mWeights.get(k);
      if (w != 0) {
        sum = sum.add(mCounts.get(mN - mStride * k).multiply(w));
      }
    }
    return sum;
  }
}
