package irvine.oeis.a291;

import irvine.math.z.Z;
import irvine.oeis.a132.A132890;
import irvine.oeis.triangle.LambdaTable;

/**
 * A291883 Number T(n,k) of symmetrically unique Dyck paths of semilength n and height k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A291883 extends LambdaTable {

  private final A132890 mFixed = new A132890();
  private Z[] mRow = {};

  // Reflection principle for paths of height at most h.
  private Z bounded(final int n, final int h) {
    if (mRow.length != n + 1) {
      mRow = new Z[n + 1];
      mRow[0] = Z.ONE;
      for (int j = 1; j <= n; ++j) {
        mRow[j] = mRow[j - 1].multiply(2 * n + 1 - j).divide(j);
      }
    }
    Z sum = Z.ZERO;
    for (int j = n % (h + 2); j <= n; j += h + 2) {
      sum = sum.add(j == n ? mRow[j] : mRow[j].multiply2());
    }
    for (int j = (n + 1) % (h + 2); j <= 2 * n; j += h + 2) {
      sum = sum.subtract(mRow[Math.min(j, 2 * n - j)]);
    }
    return sum;
  }

  /** Construct the sequence. */
  public A291883() {
    super(0, 0, n -> new Integer[] {0, n}, null);
    mLambda = (n, k) -> n == 0 ? Z.ONE : k == 0 ? Z.ZERO : bounded(n, k).subtract(bounded(n, k - 1)).add(mFixed.a(n, k)).divide2();
  }
}
