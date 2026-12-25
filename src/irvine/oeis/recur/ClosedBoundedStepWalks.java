package irvine.oeis.recur;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Nonnegative closed walks with nonzero steps of bounded magnitude.
 * @author Gregory Morse
 */
public class ClosedBoundedStepWalks extends Sequence1 {

  private final int mBound;
  private Z[] mHalf = {Z.ONE};
  private boolean mOdd = true;

  /**
   * Choose the maximum step magnitude.
   * @param bound positive step bound
   */
  public ClosedBoundedStepWalks(final int bound) {
    mBound = bound;
  }

  private Z[] advance() {
    final Z[] sums = new Z[mHalf.length + 1];
    sums[0] = Z.ZERO;
    for (int j = 0; j < mHalf.length; ++j) {
      sums[j + 1] = sums[j].add(mHalf[j]);
    }
    final Z[] next = new Z[mHalf.length + mBound];
    for (int j = 0; j < next.length; ++j) {
      final int lo = Math.max(0, j - mBound);
      final int hi = Math.min(mHalf.length, j + mBound + 1);
      final Z window = sums[hi].subtract(sums[lo]);
      next[j] = j < mHalf.length ? window.subtract(mHalf[j]) : window;
    }
    return next;
  }

  @Override
  public Z next() {
    // At the midpoint, reversing one half turns a return count into
    // the dot product of two distributions from the origin.
    final Z[] other = mOdd ? advance() : mHalf;
    Z result = Z.ZERO;
    for (int j = 0; j < mHalf.length; ++j) {
      result = result.add(mHalf[j].multiply(other[j]));
    }
    mHalf = other;
    mOdd = !mOdd;
    return result;
  }
}
