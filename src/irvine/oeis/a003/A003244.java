package irvine.oeis.a003;

import irvine.math.z.Z;

/**
 * A003244 Number of unrooted achiral trees with n nodes.
 * @author Sean A. Irvine
 */
public class A003244 extends A003241 {

  private int mN = 0;

  @Override
  public Z next() {
    Z res = super.next();
    ++mN;
    for (int k = 1; k < mN - k; ++k) {
      res = res.subtract(mSource.a(k).multiply(mSource.a(mN - k)));
    }
    if ((mN & 1) == 0) {
      final Z t = mSource.a(mN / 2);
      res = res.subtract(t.multiply(t.subtract(1)).divide2());
    }
    return res;
  }
}
