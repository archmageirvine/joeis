package irvine.oeis.a054;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A054669 Triangular array T(n,k) giving the number of labeled even graphs with n nodes and k edges for n &gt;= 0 and 0 &lt;= k &lt;= n*(n-1-[0 == n mod 2])/2 (with no trailing zeros).
 * @author Sean A. Irvine
 */
public class A054669 extends Sequence0 {

  private int mN = -1;
  private int mK = -1;
  private Z[] mRow = new Z[0];

  private void buildRow(final int n) {
    final long edges = (long) n * (n - 1) / 2;
    mRow = new Z[n * (n - 2 + (n & 1)) / 2 + 1];
    Arrays.fill(mRow, Z.ZERO);
    // Average over signs on vertices. Edges across the cut have weight -1.
    for (int s = 0; s <= n; ++s) {
      final long cut = (long) s * (n - s);
      // Coefficients of (1-x)^cut (1+x)^(edges-cut) by logarithmic differentiation.
      Z prev = Z.ZERO;
      Z t = Binomial.binomial(n, s);
      for (int k = 0; k < mRow.length; ++k) {
        mRow[k] = mRow[k].add(t);
        final Z next = t.multiply(edges - 2 * cut).subtract(prev.multiply(edges - k + 1)).divide(k + 1);
        prev = t;
        t = next;
      }
    }
  }

  @Override
  public Z next() {
    if (++mK >= mRow.length) {
      buildRow(++mN);
      mK = 0;
    }
    return mRow[mK].shiftRight(mN);
  }
}
