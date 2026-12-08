package irvine.oeis.a346;

import irvine.math.group.BinaryLinearMatrixCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A346081 Triangle read by rows. T(n,k) is the number of invertible n X n matrices over GF(2) whose primary rational canonical form has exactly k blocks, where 0 &lt;= k &lt;= n and n &gt;= 0.
 * @author Gregory Morse
 */
public class A346081 extends Sequence0 {

  private int mN = -1;
  private int mK = 0;
  private Z[] mRow = {};

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = BinaryLinearMatrixCounts.primaryBlockCounts(++mN);
      mK = 0;
    }
    return mRow[mK++];
  }
}
