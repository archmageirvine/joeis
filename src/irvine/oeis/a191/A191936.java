package irvine.oeis.a191;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A191936 Triangle read by rows of Legendre-Stirling numbers of the first kind.
 * @author Gregory Morse
 */
public class A191936 extends Sequence1 {

  private Z[] mRow = {Z.ONE};
  private int mK;

  @Override
  public Z next() {
    if (mK == mRow.length) {
      final long n = mRow.length;
      final Z[] next = new Z[mRow.length + 1];
      next[0] = Z.ONE;
      for (int k = 1; k < mRow.length; ++k) {
        next[k] = mRow[k].subtract(mRow[k - 1].multiply(n * (n - 1)));
      }
      next[mRow.length] = Z.ZERO;
      mRow = next;
      mK = 0;
    }
    return mRow[mK++];
  }
}
