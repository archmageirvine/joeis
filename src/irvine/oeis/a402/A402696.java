package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402696 Number of maximum sized subsets of {1..n} such that all sums x+y of elements x&lt;=y are distinct except possibly one.
 * @author Sean A. Irvine
 */
public class A402696 extends Sequence1 {

  private int mN = 0;
  private int mTarget = 0;
  private int[] mChosen = null;
  private int[] mFreq = null;
  private long mCount = 0;

  /**
   * Recursive enumeration of subsets.
   * @param pos next element to consider
   * @param depth number of elements currently chosen
   * @param repeated number of distinct repeated pair sums
   */
  private void search(final int pos, final int depth, final int repeated) {
    if (repeated > 1) {
      return;
    }
    if (depth == mTarget) {
      ++mCount;
      return;
    }

    final int needed = mTarget - depth;
    for (int x = pos; x <= mN - needed + 1; ++x) {
      mChosen[depth] = x;

      // Add all new pair sums, including x+x.
      int rep = repeated;
      for (int j = 0; j <= depth; ++j) {
        final int sum = x + (j == depth ? x : mChosen[j]);
        if (mFreq[sum] == 1) {
          ++rep;
        }
        ++mFreq[sum];
      }

      if (rep <= 1) {
        search(x + 1, depth + 1, rep);
      }

      // Restore pair-sum frequencies.
      for (int j = 0; j <= depth; ++j) {
        final int sum = x + (j == depth ? x : mChosen[j]);
        --mFreq[sum];
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    mChosen = new int[mN];
    mFreq = new int[2 * mN + 1];
    for (mTarget = mN; mTarget >= 1; --mTarget) {
      mCount = 0;
      search(1, 0, 0);
      if (mCount != 0) {
        return Z.valueOf(mCount);
      }
    }
    return Z.ZERO;
  }
}
