package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A000657 Median Euler numbers (the middle numbers of Arnold's shuttle triangle).
 * @author Sean A. Irvine
 */
public class A000657 extends Sequence0 {

  private Z[] mRow = null;

  // Weighted Dyck paths: a down-step from height k has weight ceil(k/2)*(2k-1).
  private void step() {
    final Z[] next = new Z[mRow.length + 1];
    for (int k = 0; k < next.length; ++k) {
      final Z up = k == 0 ? Z.ZERO : mRow[k - 1];
      next[k] = k + 1 < mRow.length ? up.add(mRow[k + 1].multiply((k / 2 + 1L) * (2L * k + 1))) : up;
    }
    mRow = next;
  }

  @Override
  public Z next() {
    if (mRow == null) {
      mRow = new Z[] {Z.ONE};
    } else {
      step();
      step();
    }
    return mRow[0];
  }
}
