package irvine.oeis.a036;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A036250 Number of trees of nonempty sets with n points. (Each node is a set of 1 or more points.).
 * @author Sean A. Irvine
 */
public class A036250 extends Sequence0 {

  private final A036249 mRooted = new A036249();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = (mN & 1) == 0 ? mRooted.a(mN / 2).negate() : Z.ZERO;
    for (int j = 1; j < mN; ++j) {
      sum = sum.add(mRooted.a(j).multiply(mRooted.a(mN - j)));
    }
    return mRooted.a(mN).subtract(sum.divide2());
  }
}
