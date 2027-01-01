package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A096608 Triangle read by rows: T(n,k)=number of Catalan knight paths in right half-plane from (0,0) to (n,k), for 0 &lt;= k &lt;= 2n, n &gt;= 0. (See A096587 for the definition of a Catalan knight.).
 * @author Gregory Morse
 */
public class A096608 extends Sequence0 {

  private Z[] mPrev = new Z[0];
  private Z[] mRow = {Z.ONE};
  private int mK;

  private Z get(final Z[] row, final int k) {
    return Math.abs(k) < row.length ? row[Math.abs(k)] : Z.ZERO;
  }

  private void advance() {
    final Z[] next = new Z[mRow.length + 2];
    for (int k = 0; k < next.length; ++k) {
      next[k] = get(mRow, k - 2).add(get(mRow, k + 2)).add(get(mPrev, k - 1)).add(get(mPrev, k + 1));
    }
    mPrev = mRow;
    mRow = next;
    mK = 0;
  }

  protected Z nextColumn(final int k) {
    final Z res = get(mRow, k);
    advance();
    return res;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      advance();
    }
    return mRow[mK++];
  }
}
