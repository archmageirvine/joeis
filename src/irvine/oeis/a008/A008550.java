package irvine.oeis.a008;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A008550 Table T(n,k), n&gt;=0 and k&gt;=0, read by antidiagonals: the k-th column given by the k-th Narayana polynomial.
 * @author Sean A. Irvine
 */
public class A008550 extends Sequence0 {

  private int mN = -1;
  private int mM = 0;

  private Z t(final int n, final int m) {
    if (m == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = m; k > 0; --k) {
      sum = sum.multiply(n).add(Binomial.binomial(m, k).multiply(Binomial.binomial(m, k - 1)));
    }
    return sum.divide(m);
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
