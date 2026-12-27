package irvine.oeis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

import irvine.math.z.Z;

/**
 * Sorted products of consecutive terms of an increasing sequence with terms greater than one.
 * @author Gregory Morse
 */
public class ConsecutiveFactorProducts extends Sequence1 {

  private static final class Window {
    private final Z mProduct;
    private final int mStart;
    private final int mLength;

    private Window(final Z product, final int start, final int length) {
      mProduct = product;
      mStart = start;
      mLength = length;
    }
  }

  private final Sequence mSource;
  private final int mMinLength;
  private final int mMaxLength;
  private final List<Z> mFactors = new ArrayList<>();
  private final PriorityQueue<Window> mWindows = new PriorityQueue<>(Comparator.comparing(w -> w.mProduct));
  private boolean mExhausted = false;
  private Z mLast = Z.ZERO;

  /**
   * Construct the sequence.
   * @param source increasing sequence of factors greater than one
   * @param minLength minimum window length, at least one
   * @param maxLength maximum window length
   */
  protected ConsecutiveFactorProducts(final Sequence source, final int minLength, final int maxLength) {
    mSource = source;
    mMinLength = minLength;
    mMaxLength = maxLength;
    Z product = Z.ONE;
    for (int k = 0; k < minLength; ++k) {
      final Z factor = factor(k);
      if (factor == null) {
        return;
      }
      product = product.multiply(factor);
    }
    mWindows.add(new Window(product, 0, minLength));
  }

  /**
   * Construct the sequence with no upper bound on the window length.
   * @param source increasing sequence of factors greater than one
   * @param minLength minimum window length, at least one
   */
  public ConsecutiveFactorProducts(final Sequence source, final int minLength) {
    this(source, minLength, Integer.MAX_VALUE);
  }

  private Z factor(final int k) {
    while (!mExhausted && mFactors.size() <= k) {
      final Z factor = mSource.next();
      if (factor == null) {
        mExhausted = true;
      } else {
        mFactors.add(factor);
      }
    }
    return k < mFactors.size() ? mFactors.get(k) : null;
  }

  @Override
  public Z next() {
    while (!mWindows.isEmpty()) {
      final Window w = mWindows.remove();
      final Z f = factor(w.mStart + w.mLength);
      if (f != null) {
        // Extend this row. Its shortest window also opens the next row.
        if (w.mLength < mMaxLength) {
          mWindows.add(new Window(w.mProduct.multiply(f), w.mStart, w.mLength + 1));
        }
        if (w.mLength == mMinLength) {
          mWindows.add(new Window(w.mProduct.divide(mFactors.get(w.mStart)).multiply(f), w.mStart + 1, w.mLength));
        }
      }
      if (!w.mProduct.equals(mLast)) {
        mLast = w.mProduct;
        return mLast;
      }
    }
    return null;
  }
}
