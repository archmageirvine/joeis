package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;

/**
 * Self-convolution recurrences with consecutive or odd left indices.
 * @author Gregory Morse
 */
public class SelfConvolutionSequence extends AbstractSequence implements DirectSequence {

  private final List<Z> mTerms = new ArrayList<>();
  private final long[] mInitial;
  private final int mMin;
  private final IntUnaryOperator mCount;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param min minimum index of the second factor
   * @param initial initial terms starting at index 1
   */
  protected SelfConvolutionSequence(final int min, final long... initial) {
    super(1);
    mMin = min;
    mInitial = initial.clone();
    mCount = null;
  }

  /**
   * Construct the recurrence with odd left indices starting at 1.
   * @param count number of products for a given one-based index
   * @param initial initial terms starting at index 1
   */
  protected SelfConvolutionSequence(final IntUnaryOperator count, final long... initial) {
    super(1);
    mMin = 0;
    mInitial = initial.clone();
    mCount = count;
  }

  protected Z initial(final int n) {
    return Z.valueOf(mInitial[n - 1]);
  }

  private Z convolution(final int n) {
    if (mCount != null) {
      Z sum = Z.ZERO;
      final int count = mCount.applyAsInt(n);
      for (int i = 0; i < count; ++i) {
        sum = sum.add(mTerms.get(2 * i).multiply(mTerms.get(n - 2 - 2 * i)));
      }
      return sum;
    }
    Z sum = (n & 1) == 0 && n / 2 >= mMin ? mTerms.get(n / 2 - 1).square() : Z.ZERO;
    for (int k = Math.min((n - 1) / 2, n - mMin); k > 0; --k) {
      final Z product = mTerms.get(k - 1).multiply(mTerms.get(n - k - 1));
      sum = sum.add(k < mMin ? product : product.multiply2());
    }
    return sum;
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n - getOffset());
    while (mTerms.size() <= index) {
      final int k = mTerms.size() + 1;
      mTerms.add(k <= mInitial.length ? initial(k) : convolution(k));
    }
    return mTerms.get(index);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a((long) getOffset() + mN++);
  }
}
