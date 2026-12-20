package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A052302 Number of Greg trees with n black nodes.
 * @author Sean A. Irvine
 */
public class A052302 extends Sequence0 {

  // After Alois P. Heinz
  private final A052300 mRooted = new A052300();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = mRooted.a(mN);
    for (int j = 1; j < mN; ++j) {
      sum = sum.subtract(mRooted.a(j).multiply(mRooted.a(mN - j)));
    }
    return sum;
  }
}
