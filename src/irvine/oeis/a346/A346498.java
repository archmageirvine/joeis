package irvine.oeis.a346;

import irvine.math.group.MatrixPrimaryCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A346498 Irregular triangular array read by rows. T(n,k) is the number of n X n matrices over GF(2) whose characteristic polynomial has exactly k distinct irreducible factors.
 * @author Gregory Morse
 */
public class A346498 extends Sequence1 {

  private final MatrixPrimaryCounts mCounts = new MatrixPrimaryCounts(2, MatrixPrimaryCounts.Mode.ALL, 1, Integer.MAX_VALUE);
  private int mN = 0;
  private Z[] mRow = new Z[0];
  private int mK = 0;

  @Override
  public Z next() {
    if (mK >= mRow.length) {
      mRow = mCounts.row(++mN);
      mK = 1;
    }
    return mRow[mK++];
  }
}
