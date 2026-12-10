package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402920 Square array read by descending antidiagonals: T(n,k) = (n^2 + 4*n + 4*k^2 + 4*k)/4 + n*k + ((-1)^n-1)/8.
 * @author Sean A. Irvine
 */
public class A402920 extends Sequence0 {

  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long k) {
    return Z.valueOf(n).add(4).multiply(n).add(Z.valueOf(4 * k).add(4).multiply(k)).multiply2()
      .add(Z.valueOf(8 * n).multiply(k))
      .add(Z.NEG_ONE.pow(n).subtract(1))
      .divide(8);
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
