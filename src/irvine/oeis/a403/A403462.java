package irvine.oeis.a403;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403462 Array read by falling antidiagonals: T(n, k) is the coefficient of z^n in the series expansion at z=0 of the g.f. G(z) satisfying G(z)^k * (1 - k^2 * z * G(z)) = 1 with G(0) = 1, for n &gt;= 0, k &gt;= 1.
 * @author Sean A. Irvine
 */
public class A403462 extends Sequence0 {

  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long k) {
    return Binomial.binomial(new Q(k * n + n + 1, k), n).multiply(Z.valueOf(k).pow(2 * n)).divide(k * n + n + 1).toZ();
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mM, mN - mM + 1);
  }
}
