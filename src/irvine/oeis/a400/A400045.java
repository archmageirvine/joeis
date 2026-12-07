package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A400045 Number of subsets of {0, 1, ..., n-1} in which every positive difference d occurs at most d-1 times.
 * @author Sean A. Irvine
 */
public class A400045 extends Sequence0 {

  private int mN = -1;
  private int[] mR;
  private int[] mPoints;
  private Z mCount;

  private void search(final int start, final int depth) {
    // Count the current subset
    mCount = mCount.add(Z.ONE);
    for (int x = start; x < mN; ++x) {
      boolean ok = true;
      // Check all differences between x and previously selected points
      for (int j = 0; j < depth; ++j) {
        final int d = x - mPoints[j];
        if (mR[d] >= d - 1) {
          ok = false;
          break;
        }
      }
      if (ok) {
        // Add the new differences
        for (int j = 0; j < depth; ++j) {
          ++mR[x - mPoints[j]];
        }
        mPoints[depth] = x;
        search(x + 1, depth + 1);
        // Backtrack
        for (int j = 0; j < depth; ++j) {
          --mR[x - mPoints[j]];
        }
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    mR = new int[mN + 1];
    mPoints = new int[mN];
    mCount = Z.ZERO;
    search(0, 0);
    return mCount;
  }
}
