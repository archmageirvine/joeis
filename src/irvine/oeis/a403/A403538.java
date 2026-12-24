package irvine.oeis.a403;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403538 Array read by falling antidiagonals: T(n,k) = [x^n] ((1 - x)^k - k^2*x)^(-1/k) for n &gt;= 0, k &gt;= 1.
 * @author Sean A. Irvine
 */
public class A403538 extends Sequence0 {

  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long k) {
    return Rationals.SINGLETON.sum(0, n, j -> Binomial.binomial(new Q(-1, k), j).multiply(Binomial.binomial(n + k * j - j, n - j)).multiply(Z.valueOf(- k * k).pow(j))).toZ();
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
