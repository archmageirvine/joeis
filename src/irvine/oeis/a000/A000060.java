package irvine.oeis.a000;

import irvine.math.z.Z;

/**
 * A000060 Number of signed trees with n nodes.
 * @author Sean A. Irvine
 */
public class A000060 extends A000151 {

  @Override
  public Z next() {
    Z r = super.next();
    final int n = mN + 1;
    if ((n & 1) == 0) {
      r = r.add(rooted(n / 2));
    }
    for (int k = 1; k < n; ++k) {
      r = r.subtract(rooted(k).multiply(rooted(n - k)));
    }
    return r;
  }
}
