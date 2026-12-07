package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400044 a(n) is the least g such that a g-Golomb ruler with g+n marks can have diameter g+2n-2.
 * @author Sean A. Irvine
 */
public class A400044 extends Sequence1 {

  // After John Akwei

  private int mN;
  private int mM;
  private int[] mCount;
  private int[] mHoles;

  private boolean search(final int start, final int depth) {
    if (depth == mN - 1) {
      return true;
    }
    final int remaining = mN - 1 - depth;
    for (int h = start; h <= mM - remaining; ++h) {
      // Add the contributions of this hole.
      for (int j = 0; j < depth; ++j) {
        ++mCount[h - mHoles[j]];
      }
      for (int d = h + 1; d <= mM; ++d) {
        ++mCount[d];
      }
      for (int d = mM - h + 1; d <= mM; ++d) {
        ++mCount[d];
      }
      // Check the constraints for all affected distances.
      boolean ok = true;
      for (int j = 0; j < depth && ok; ++j) {
        final int d = h - mHoles[j];
        ok = mCount[d] <= d - 1;
      }
      for (int d = h + 1; d <= mM && ok; ++d) {
        ok = mCount[d] <= d - 1;
      }
      for (int d = mM - h + 1; d <= mM && ok; ++d) {
        ok = mCount[d] <= d - 1;
      }
      mHoles[depth] = h;
      if (ok && search(h + 1, depth + 1)) {
        return true;
      }
      // Undo the contributions before trying the next hole.
      for (int j = 0; j < depth; ++j) {
        --mCount[h - mHoles[j]];
      }
      for (int d = h + 1; d <= mM; ++d) {
        --mCount[d];
      }
      for (int d = mM - h + 1; d <= mM; ++d) {
        --mCount[d];
      }
    }
    return false;
  }

  private boolean ok(final int m) {
    mM = m;
    mCount = new int[mM + 1];
    mHoles = new int[mN - 1];
    return search(1, 0);
  }

  @Override
  public Z next() {
    ++mN;
    mM = 2 * mN - 1;
    while (!ok(mM)) {
      ++mM;
    }
    return Z.valueOf(mM - 2L * mN + 2);
  }
}
