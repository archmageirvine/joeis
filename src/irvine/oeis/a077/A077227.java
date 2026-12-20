package irvine.oeis.a077;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A077227 Triangle T(n,k) of compositions of n into exactly k parts each no more than k.
 * @author Sean A. Irvine
 */
public class A077227 extends Sequence0 {

  private int mN = 0;
  private int mM = -1;

  Z t(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (long j = 0; j <= k && n - j * k >= k; ++j) {
      sum = sum.signedAdd((j & 1) == 0, Binomial.binomial(k, j).multiply(Binomial.binomial(n - j * k - 1, k - 1)));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mN, mM);
  }
}
