package irvine.oeis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

import irvine.math.z.Z;

/**
 * Sorted products of distinct terms greater than one from an increasing sequence.
 * @author Gregory Morse
 */
public class DistinctFactorProducts extends Sequence1 {

  private static final class State {
    private final Z mProduct;
    private final int mLastFactor;
    private final int mSize;

    private State(final Z product, final int lastFactor, final int size) {
      mProduct = product;
      mLastFactor = lastFactor;
      mSize = size;
    }
  }

  private final Sequence mSource;
  private final int mMinFactors;
  private final int mMaxFactors;
  private final List<Z> mFactors = new ArrayList<>();
  private final TreeSet<State> mPending = new TreeSet<>(Comparator
    .comparing((State s) -> s.mProduct).thenComparingInt(s -> s.mLastFactor).thenComparingInt(s -> s.mSize));
  private Z mLast = Z.ZERO;
  private boolean mExhausted = false;

  /**
   * Construct the sequence.
   * @param source increasing terms (initial values at most one are skipped)
   * @param minFactors minimum number of factors
   * @param maxFactors maximum number of factors
   */
  public DistinctFactorProducts(final Sequence source, final int minFactors, final int maxFactors) {
    mSource = source;
    mMinFactors = minFactors;
    mMaxFactors = maxFactors;
    mPending.add(new State(Z.ONE, -1, 0));
  }

  /**
   * Construct the sequence without an upper bound on the number of factors.
   * @param source increasing terms (initial values at most one are skipped)
   * @param includeOne whether to emit the empty product
   */
  protected DistinctFactorProducts(final Sequence source, final boolean includeOne) {
    this(source, includeOne ? 0 : 1, Integer.MAX_VALUE);
  }

  private Z factor(final int k) {
    while (!mExhausted && mFactors.size() <= k) {
      final Z next = mSource.next();
      if (next == null) {
        mExhausted = true;
      } else if (next.compareTo(Z.ONE) > 0) {
        mFactors.add(next);
      }
    }
    return k < mFactors.size() ? mFactors.get(k) : null;
  }

  @Override
  public Z next() {
    while (!mPending.isEmpty()) {
      final State state = mPending.pollFirst();
      final int k = state.mLastFactor + 1;
      final Z f = factor(k);
      if (f != null) {
        // A nonempty subset has a unique parent: remove the largest
        // index if its predecessor is present, otherwise decrement it.
        if (state.mSize < mMaxFactors) {
          mPending.add(new State(state.mProduct.multiply(f), k, state.mSize + 1));
        }
        if (state.mLastFactor >= 0) {
          mPending.add(new State(state.mProduct.divide(mFactors.get(k - 1)).multiply(f), k, state.mSize));
        }
      }
      if (state.mSize >= mMinFactors && !mLast.equals(state.mProduct)) {
        mLast = state.mProduct;
        return mLast;
      }
    }
    return null;
  }
}
