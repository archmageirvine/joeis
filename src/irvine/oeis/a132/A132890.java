package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A132890 Triangle read by rows: T(n,k) is the number of left factors of Dyck paths of length n that have height k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A132890 extends LambdaTable {

  private Z[] mRow = {Z.ONE};

  // Reflection at the two barriers leaves two residue classes of Pascal's row.
  private Z bounded(final int n, final int h) {
    if (mRow.length != n + 1) {
      mRow = new Z[n + 1];
      mRow[0] = Z.ONE;
      for (int j = 1; j <= n; ++j) {
        mRow[j] = mRow[j - 1].multiply(n + 1 - j).divide(j);
      }
    }
    final int d = h + 2;
    Z sum = Z.ZERO;
    for (int j = ((n + 1) / 2) % d; j <= n; j += d) {
      sum = sum.add(mRow[j]);
    }
    for (int j = ((n + h) / 2 + 1) % d; j <= n; j += d) {
      sum = sum.subtract(mRow[j]);
    }
    return sum;
  }

  /** Construct the sequence. */
  public A132890() {
    super(1, 1, n -> new Integer[] {1, n}, null);
    mLambda = (n, k) -> bounded(n, k).subtract(bounded(n, k - 1));
  }
}
