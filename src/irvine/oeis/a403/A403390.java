package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403390 Array read by falling antidiagonals: T(n, k) = [z^n] (2*k + 1 - z - (2*k + 1)*sqrt(1 - (4*k + 2)*z + z^2))/(2*k*(k + 1)*z*sqrt(1 - (4*k + 2)*z + z^2)) for n &gt;= 0, k &gt;= 1.
 * @author Sean A. Irvine
 */
public class A403390 extends Sequence0 {

  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long k) {
    return Integers.SINGLETON.sum(0, n, j -> Binomial.binomial(n, j).multiply(Binomial.binomial(n + j + 2, j + 1)).multiply(Z.valueOf(k).pow(j)));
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
