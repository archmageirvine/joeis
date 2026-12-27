package irvine.oeis.a344;

import irvine.math.group.MatrixPrimaryCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A344873 Irregular triangle read by rows. T(n,k) is the number of n X n matrices over GF(2) whose characteristic polynomial is a product of k distinct squarefree irreducible factors.
 * @author Gregory Morse
 */
public class A344873 extends Sequence0 {

  private final MatrixPrimaryCounts mCounts = new MatrixPrimaryCounts(2, MatrixPrimaryCounts.Mode.SQUAREFREE, 1, Integer.MAX_VALUE);
  private int mN = -1;
  private Z[] mRow = new Z[0];
  private int mK = 0;

  @Override
  public Z next() {
    if (mK >= mRow.length) {
      mRow = mCounts.row(++mN);
      mK = 0;
    }
    return mRow[mK++];
  }
}
