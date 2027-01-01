
package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403206 Number of ordered graceful labelings of the path graph on n vertices.
 * @author Sean A. Irvine
 */
public class A403206 extends Sequence1 {

  private int mN = 0;

  private boolean[] mUsed;
  private boolean[] mDiff;
  private int mFirst;
  private Z mCount;

  private void search(final int pos, final int last, final int direction) {
    if (pos == mN) {
      if (mN == 1 || mFirst < last) {
        mCount = mCount.add(1);
      }
      return;
    }
    for (int v = 0; v < mN; ++v) {
      if (mUsed[v]) {
        continue;
      }
      final int d = Math.abs(v - last);
      if (d == 0 || mDiff[d]) {
        continue;
      }
      final int dir = Integer.compare(v, last);
      // Directions must alternate.
      if (direction != 0 && dir == direction) {
        continue;
      }
      mUsed[v] = true;
      mDiff[d] = true;
      search(pos + 1, v, dir);
      mUsed[v] = false;
      mDiff[d] = false;
    }
  }

  @Override
  public Z next() {
    ++mN;
    mUsed = new boolean[mN];
    mDiff = new boolean[mN];
    mCount = Z.ZERO;
    for (int v = 0; v < mN; ++v) {
      mFirst = v;
      mUsed[v] = true;
      search(1, v, 0);
      mUsed[v] = false;
    }
    return mCount;
  }
}
