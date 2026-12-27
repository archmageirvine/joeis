package irvine.oeis.a350;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A350272 Triangle T(n,k), n &gt;= 1, 0 &lt;= k &lt;= n-1, read by rows, where T(n,k) is the number of solutions to 1 +- 2 +- 3 +- ... +- n == k (mod n).
 * @author Gregory Morse
 */
public class A350272 extends Sequence1 {

  private Z[] mRow = new Z[0];
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mRow.length) {
      final int n = mK + 1;
      mK = 0;
      mRow = new Z[n];
      Arrays.fill(mRow, Z.ZERO);
      mRow[1 % n] = Z.ONE;
      for (int j = 2; j <= n; ++j) {
        final Z[] next = new Z[n];
        for (int k = 0; k < n; ++k) {
          next[k] = mRow[(k + j) % n].add(mRow[(k + n - j) % n]);
        }
        mRow = next;
      }
    }
    return mRow[mK++];
  }
}
