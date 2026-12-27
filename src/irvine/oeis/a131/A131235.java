package irvine.oeis.a131;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a062.A062154;

/**
 * A131235 Triangle read by rows: T(n,k) is number of (n-k) X k matrices, k=0..n, with nonnegative integer entries and every row and column sum &lt;= 2.
 * @author Sean A. Irvine
 */
public class A131235 extends Sequence0 {

  private final A062154 mNonempty = new A062154();
  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z[]> mChoose = new ArrayList<>();
  private int mN = -1;
  private int mM = 0;

  protected Z t(final int m0, final int n0) {
    final int m = Math.min(m0, n0);
    final int n = Math.max(m0, n0);
    while (mRows.size() <= m) {
      final int k = mRows.size();
      final Z[] row = new Z[2 * k + 1];
      for (int j = 0; j < row.length; ++j) {
        row[j] = mNonempty.next();
      }
      mRows.add(row);
    }
    while (mChoose.size() <= n) {
      final int k = mChoose.size();
      final Z[] row = new Z[k + 1];
      row[0] = Z.ONE;
      for (int i = 1; i <= k; ++i) {
        row[i] = row[i - 1].multiply(k - i + 1).divide(i);
      }
      mChoose.add(row);
    }
    // Choose the nonzero rows and columns, and fill them using A062154.
    Z sum = Z.ZERO;
    for (int i = 0; i <= m; ++i) {
      Z count = Z.ZERO;
      for (int j = (i + 1) / 2; j <= Math.min(2 * i, n); ++j) {
        count = count.add(mRows.get(i)[j].multiply(mChoose.get(n)[j]));
      }
      sum = sum.add(count.multiply(mChoose.get(m)[i]));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mM, mN - mM);
  }
}
