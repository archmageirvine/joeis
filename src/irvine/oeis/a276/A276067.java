package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence2;
import irvine.oeis.a082.A082582;

/**
 * A276067 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having length of first descent k (n&gt;=2, 1&lt;=k&lt;=n-1). A descent is a maximal sequence of consecutive down steps.
 * @author Gregory Morse
 */
public class A276067 extends Sequence2 {

  private final Sequence mTotals = new A082582().skip(2);
  private Z[] mRow = {};
  private int mK;

  @Override
  public Z next() {
    if (mK == mRow.length) {
      // Pascal recurrence for k >= 2. Recover the first column from the row sum.
      final Z[] row = new Z[mK + 1];
      Z remaining = mTotals.next();
      for (int j = 1; j <= mK; ++j) {
        row[j] = j == mK ? mRow[j - 1] : mRow[j - 1].add(mRow[j]);
        remaining = remaining.subtract(row[j]);
      }
      row[0] = remaining;
      mRow = row;
      mK = 0;
    }
    return mRow[mK++];
  }
}
