package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.a008.A008315;

/**
 * A357824 Total number A(n,k) of k-tuples of semi-Dyck paths from (0,0) to (n,n-2*j) for j=0..floor(n/2); square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A357824 extends A008315 {

  private int mD = -1;
  private int mRow = 0;

  @Override
  public Z next() {
    if (++mRow > mD) {
      ++mD;
      mRow = 0;
    }
    Z sum = Z.ZERO;
    for (int j = 0; j <= mRow / 2; ++j) {
      sum = sum.add(t(mRow, j).pow(mD - mRow));
    }
    return sum;
  }
}
