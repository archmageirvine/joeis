package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403605 Irregular triangle read by rows: T(n,m) is the maximum irregularity of a graph with n vertices and m edges, n &gt;= 1, 0 &lt;= m &lt;= n*(n-1)/2.
 * @author Sean A. Irvine
 */
public class A403605 extends Sequence1 {

  // After Andrew Howroyd

  private long mN = 1;
  private long mM = -1;

  private Z t(final long n, final long m) {
    if (m >= Functions.BINOMIAL.l(n, 2)) {
      return Z.ZERO;
    }
    long k = 0;
    while ((k + 1) * n - (k + 2) * (k + 1) / 2 <= m) {
      ++k;
    }
    final long c = m - (k * n - Functions.BINOMIAL.l(k + 1, 2));
    return Z.valueOf(k).multiply(n - k).multiply(n - k - 1).add(Z.valueOf(c).multiply(c - 2 * k - 1));
  }

  @Override
  public Z next() {
    if (++mM > Functions.BINOMIAL.l(mN, 2)) {
      ++mN;
      mM = 0;
    }
    return t(mN, mM);
  }
}
