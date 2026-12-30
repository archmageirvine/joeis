package irvine.oeis.recur;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicIntArray;

/**
 * Start with 1 and a specified second term, then take the least unused
 * positive integer satisfying a condition on the preceding terms.
 * @author Gregory Morse
 */
public abstract class GreedyAdjacentSequence extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private final DynamicIntArray mValues = new DynamicIntArray();
  private final int mSecond;
  private int mN = 0;
  private int mLeast = 1;
  private int mOlder = 0;
  private int mLast = 0;

  protected GreedyAdjacentSequence(final int second) {
    mSecond = second;
  }

  protected boolean used(final int k) {
    return mUsed.get(k);
  }

  protected int statistic(final int k) {
    return k;
  }

  // Cache a statistic when the selection rule needs it repeatedly.
  protected final int value(final int k) {
    for (int j = Math.max(1, mValues.length()); j <= k; ++j) {
      mValues.set(j, statistic(j));
    }
    return mValues.get(k);
  }

  protected abstract boolean accept(int n, int older, int last, int k);

  @Override
  public Z next() {
    ++mN;
    int k = mN == 2 ? mSecond : mLeast;
    if (mN > 2) {
      while (!accept(mN, mOlder, mLast, k)) {
        k = mUsed.nextClearBit(Math.incrementExact(k));
      }
    }
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    mOlder = mLast;
    mLast = k;
    return Z.valueOf(k);
  }
}
