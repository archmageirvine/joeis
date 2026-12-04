package irvine.oeis.a402;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402464 Triangle read by rows: T(n,k) is the number of acyclic digraphs (or DAGs) on n labeled nodes in which every node has in-degree at most 3 and the longest directed path has k arcs, n &gt;= 1, 0 &lt;= k &lt;= n-1.
 * @author Sean A. Irvine
 */
public class A402464 extends Sequence0 {

  private static final int D = 3;

  private int mN = 0;
  private Z[] mRow = {};
  private int mPos = 0;

  private static Z f(final int p, final int q) {
    Z sum = Z.ZERO;
    for (int i = 1; i <= D; ++i) {
      sum = sum.add(Binomial.binomial(p + q, i).subtract(Binomial.binomial(q, i)));
    }
    return sum;
  }

  private void computeRow() {
    ++mN;
    mRow = new Z[mN];
    for (int r = 0; r < mN; ++r) {
      mRow[r] = Z.ZERO;
    }
    final Map<String, Z> h = new HashMap<>();
    for (int m = 1; m <= mN; ++m) {
      h.put(key(m, m, 0), Binomial.binomial(mN, m));
    }
    for (int u = 1; u < mN; ++u) {
      for (int p = 1; p <= u; ++p) {
        for (int r = 0; r < u; ++r) {
          final Z w = h.getOrDefault(key(u, p, r), Z.ZERO);
          if (!w.isZero()) {
            final Z factor = f(p, u - p);
            for (int m = 1; m <= mN - u; ++m) {
              final String k = key(u + m, m, r + 1);
              final Z v = w.multiply(Binomial.binomial(mN - u, m))
                .multiply(factor.pow(m));
              h.merge(k, v, Z::add);
            }
          }
        }
      }
    }
    for (int p = 1; p <= mN; ++p) {
      for (int r = 0; r < mN; ++r) {
        mRow[r] = mRow[r].add(h.getOrDefault(key(mN, p, r), Z.ZERO));
      }
    }
    mPos = 0;
  }

  private static String key(final int u, final int p, final int r) {
    return u + "," + p + "," + r;
  }

  @Override
  public Z next() {
    if (mPos >= mRow.length) {
      computeRow();
    }
    return mRow[mPos++];
  }
}
