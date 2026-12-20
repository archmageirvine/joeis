package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A052326 Number of asymmetric trees with a forbidden limb of length 3.
 * @author Sean A. Irvine
 */
public class A052326 extends Sequence0 {

  private final A052325 mRooted = new A052325();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN <= 10) {
      return mN <= 1 ? Z.ONE : Z.ZERO;
    }
    Z sum = (mN & 1) == 0 ? mRooted.a(mN / 2) : Z.ZERO;
    for (int j = 1; j < mN; ++j) {
      sum = sum.add(mRooted.a(j).multiply(mRooted.a(mN - j)));
    }
    return mRooted.a(mN).subtract(sum.divide2());
  }
}
