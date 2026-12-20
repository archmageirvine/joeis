package irvine.oeis.a005;

import irvine.math.z.Z;

/**
 * A005201 Total number of fixed points in trees with n nodes.
 * @author Sean A. Irvine
 */
public class A005201 extends A005200 {

  @Override
  public Z next() {
    super.next();
    final int n = mF.size() - 1;
    Z sum = mTrees.a(n);
    for (int k = 1; 2 * k <= n; ++k) {
      sum = sum.subtract(mTrees.a(n - 2 * k).multiply(mF.get(k)));
    }
    return (n & 1) == 0 ? sum.subtract(mF.get(n / 2)) : sum;
  }
}
