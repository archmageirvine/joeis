package irvine.oeis.a210;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A210252 Triangle read by rows: T(n,k) is the number of c-nets with n+1 faces and k+1 vertices, 1 &lt;= k &lt;= n. But see A290326 for a better version.
 * @author Sean A. Irvine
 */
public class A210252 extends Sequence1 {

  /**
   * The number of simple quadrangulations.
   * @param m vertices
   * @param n faces
   * @return the number of simple quadrangulations
   */
  public static Z qStar(final int m, final int n) {
    if (m > n) {
      throw new UnsupportedOperationException(); // not defined
    }
    if (m <= (n + 2) / 2) {
      return Z.ZERO;
    }
    // Sum over one index by first extracting y from (1+x+y)^(-3).
    // The remaining x coefficient is a binomial coefficient.
    final long twiceM = 2L * m;
    long xTop = 2L * n - 3;
    Z y = Binomial.binomial(twiceM, n - 1);
    Z x = Binomial.binomial(xTop, m - 1);
    Z xLower = Binomial.binomial(xTop, m - 2);
    Z sum = Z.ZERO;
    for (long j = 0; j < n; ++j) {
      final long l = n - 1L - j;
      Z term = x.multiply(y).multiply((j + 1) * (j + 2) / 2);
      if (j != 0) {
        final Z yLower = y.multiply(twiceM - l).divide(twiceM);
        term = term.add(xLower.multiply(yLower).multiply(2 * j * (j + 1)));
      }
      sum = sum.signedAdd((j & 1) == 1, term);
      if (l > 0) {
        y = y.multiply(l).divide(twiceM - l + 1);
        x = x.multiply(xTop - m + 1).divide(xTop);
        xLower = xLower.multiply(xTop - m + 2).divide(xTop);
        --xTop;
      }
    }
    return sum;
  }

  private int mN = 0;
  private int mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    return qStar(mM, mN);
  }
}
