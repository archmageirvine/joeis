package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.triangle.PowerColumnRecurrenceTriangle;

/**
 * A101897 Triangle T, read by rows, such that column k equals column 0 of T^(k+1), where column 0 of T allows the n-th row sums to be zero for n&gt;0 and where T^k is the k-th power of T as a lower triangular matrix.
 * @author Gregory Morse
 */
public class A101897 extends PowerColumnRecurrenceTriangle {

  @Override
  protected Z leadingTerm(final int n, final Z[] row) {
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.subtract(row[k]);
    }
    return sum;
  }
}
