package irvine.oeis.a128;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A128320 Triangle, read by rows, where T(n,k) equals the dot product of the vector of terms in row n that are to the right of T(n,k) with the vector of terms in column k that are above T(n,k) for n&gt;k+1&gt;0, with the odd numbers in the secondary diagonal and all 1's in the main diagonal.
 * @author Gregory Morse
 */
public class A128320 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private int mK;

  protected Z[] nextRow() {
    final int n = mRows.size();
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    if (n > 0) {
      row[n - 1] = Z.valueOf(2L * n - 1);
    }
    for (int k = n - 2; k >= 0; --k) {
      Z sum = Z.ZERO;
      for (int j = k; j < n; ++j) {
        sum = sum.add(row[j + 1].multiply(mRows.get(j)[k]));
      }
      row[k] = sum;
    }
    mRows.add(row);
    return row;
  }

  @Override
  public Z next() {
    if (mK == mRows.size()) {
      nextRow();
      mK = 0;
    }
    return mRows.get(mRows.size() - 1)[mK++];
  }
}
