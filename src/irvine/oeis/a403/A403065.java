package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403065 Square array A(n,k) = binomial(n+1,2) + k*binomial(n+3,4), n &gt;= 1, k &gt;= 0, read by antidiagonals: A(n,k) is the sum of the internal entries in rows 2 through n+1 of the generalized Rascal triangle with entries 1 + k*m*(r-m).
 * @author Sean A. Irvine
 */
public class A403065 extends Sequence1 {

  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long k) {
    return Binomial.binomial(n + 1, 2).add(Binomial.binomial(n + 3, 4).multiply(k));
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mM + 1, mN - mM);
  }
}
