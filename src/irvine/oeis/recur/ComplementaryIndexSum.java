package irvine.oeis.recur;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Increasing sequence a(n) = b(h*n) + b(k*n), where b is its positive complement.
 * @author Gregory Morse
 */
public class ComplementaryIndexSum extends Sequence0 {

  private final int mH;
  private final int mK;
  private final List<Z> mB = new ArrayList<>();
  private final Queue<Z> mPending = new ArrayDeque<>();
  private Z mLeast = Z.ONE;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param h smaller index multiplier
   * @param k larger index multiplier
   */
  protected ComplementaryIndexSum(final int h, final int k) {
    mH = h;
    mK = k;
  }

  @Override
  public Z next() {
    // All future sums exceed b(k*n), so only earlier sums need to be skipped.
    final int last = Math.multiplyExact(mK, mN);
    while (mB.size() <= last) {
      while (mLeast.equals(mPending.peek())) {
        mPending.remove();
        mLeast = mLeast.add(1);
      }
      mB.add(mLeast);
      mLeast = mLeast.add(1);
    }
    final Z sum = mB.get(mH * mN++).add(mB.get(last));
    mPending.add(sum);
    return sum;
  }
}
