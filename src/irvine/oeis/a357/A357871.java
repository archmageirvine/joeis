package irvine.oeis.a357;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a008.A008315;

/**
 * A357871 Total number of n-multisets of semi-Dyck paths from (0,0) to (n,n-2*j) for j=0..floor(n/2).
 * @author Gregory Morse
 */
public class A357871 extends A008315 {

  private int mRow = -1;

  @Override
  public Z next() {
    ++mRow;
    Z sum = Z.ZERO;
    for (int j = 0; j <= mRow / 2; ++j) {
      sum = sum.add(Binomial.binomial(t(mRow, j).add(mRow - 1), Z.valueOf(mRow)));
    }
    return sum;
  }
}
