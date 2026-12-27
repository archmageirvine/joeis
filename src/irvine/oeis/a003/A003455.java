package irvine.oeis.a003;

import irvine.math.z.Z;

/**
 * A003455 Number of nonequivalent dissections of an n-gon by nonintersecting diagonals up to rotation.
 * @author Sean A. Irvine
 */
public class A003455 extends A003447 {

  {
    setOffset(3);
  }

  private int mN = 0;

  @Override
  public Z next() {
    final int n = ++mN + 2;
    Z sum = Z.ZERO;
    for (int k = 1; k <= n - 2; ++k) {
      sum = sum.add(rooted(k, n));
    }
    // Remove unordered pairs of distinct nontrivial branches. With z=1,
    // 2V^2 = (1+x)V - x, so only three coefficients of V are needed.
    Z pairs = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      pairs = pairs.add(mV.v(k, n)).subtract(mV.v(k, n - 1).multiply(3));
      if ((n & 1) == 0) {
        pairs = pairs.subtract(mV.v(k, n / 2).multiply2());
      }
    }
    return sum.subtract(pairs.divide(4));
  }
}
