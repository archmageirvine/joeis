package irvine.oeis.a129;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A129104 Triangle T, read by rows, where row n (shifted left) of T equals row 0 of matrix power T^n for n&gt;=0.
 * @author Gregory Morse
 */
public class A129104 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private Z[] mRow = {Z.ONE, Z.ONE};
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRows.add(mRow);
      // Multiply the preceding row (without the leading 1) by T.
      final Z[] row = new Z[mRow.length + 1];
      row[0] = Z.ONE;
      for (int k = 1; k < row.length; ++k) {
        Z sum = Z.ZERO;
        for (int j = Math.max(0, k - 2); j < mRows.size(); ++j) {
          sum = sum.add(mRow[j + 1].multiply(mRows.get(j)[k - 1]));
        }
        row[k] = sum;
      }
      mRow = row;
      mK = 0;
    }
    return mRow[mK++];
  }
}
