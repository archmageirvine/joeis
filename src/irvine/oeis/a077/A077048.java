package irvine.oeis.a077;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A077048 Doubly restricted composition numbers: number of compositions of [n^2/2] into up to n positive integers each no more than n.
 * @author Sean A. Irvine
 */
public class A077048 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ONE;
    }
    final long m = mN * mN / 2;
    Z sum = Z.ZERO;
    for (long k = 1; k <= mN; ++k) {
      // Inclusion-exclusion for k positive parts bounded by n.
      for (long j = 0; j <= k && m - j * mN >= k; ++j) {
        sum = sum.signedAdd((j & 1) == 0, Binomial.binomial(k, j).multiply(Binomial.binomial(m - j * mN - 1, k - 1)));
      }
    }
    return sum;
  }
}
