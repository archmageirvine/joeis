package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403078 Number of integers k with n^2 &lt;= k &lt; (n+1)^2 such that k has at least 5 divisors.
 * @author Sean A. Irvine
 */
public class A403078 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long cnt = 0;
    for (long k = mN * mN; k < (mN + 1) * (mN + 1); ++k) {
      if (Functions.SIGMA0.z(k).compareTo(Z.FIVE) >= 0) {
        ++cnt;
      }
    }
    return Z.valueOf(cnt);
  }
}
