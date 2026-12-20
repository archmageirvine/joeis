package irvine.oeis.a147;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A147315 L-matrix for Euler numbers A000111(n+1).
 * @author Sean A. Irvine
 */
public class A147315 extends Sequence0 {

  private Z[] mRow = {Z.ZERO, Z.ONE};
  private int mPos = 0;

  @Override
  public Z next() {
    if (++mPos >= mRow.length) {
      // Replace P by x(P + P' + P''/2).
      final Z[] next = new Z[mRow.length + 1];
      next[0] = Z.ZERO;
      for (int k = 1; k < next.length; ++k) {
        next[k] = mRow[k - 1];
        if (k < mRow.length) {
          next[k] = next[k].add(mRow[k].multiply(k));
        }
        if (k + 1 < mRow.length) {
          next[k] = next[k].add(mRow[k + 1].multiply(k * (k + 1L) / 2));
        }
      }
      mRow = next;
      mPos = 1;
    }
    return mRow[mPos];
  }
}
