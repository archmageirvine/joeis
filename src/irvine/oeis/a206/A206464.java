package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A206464 Number of length-n Catalan-RGS (restricted growth strings) such that the RGS is a valid mixed-radix number in falling factorial basis.
 * @author Gregory Morse
 */
public class A206464 extends Sequence0 {

  private Z[] mLeft = {Z.ONE};
  private Z[] mRight = {Z.ONE, Z.ONE};
  private int mN = -1;

  @Override
  public Z next() {
    // Split at floor(n/2). On the left the factorial bounds are automatic.
    if (++mN > 1) {
      Z sum = Z.ZERO;
      if ((mN & 1) == 0) {
        final Z[] row = new Z[mLeft.length + 1];
        for (int j = mLeft.length - 1; j >= 0; --j) {
          sum = sum.add(mLeft[j]);
          row[j + 1] = sum;
        }
        row[0] = sum;
        mLeft = row;
      } else {
        final Z[] row = new Z[mRight.length + 1];
        sum = mRight[0];
        for (int j = 0; j < row.length; ++j) {
          if (j + 1 < mRight.length) {
            sum = sum.add(mRight[j + 1]);
          }
          row[j] = sum;
        }
        mRight = row;
      }
    }
    Z total = Z.ZERO;
    for (int k = 0; k < mLeft.length; ++k) {
      total = total.add(mLeft[k].multiply(mRight[k]));
    }
    return total;
  }
}
