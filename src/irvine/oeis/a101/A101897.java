package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.triangle.PowerColumnRecurrenceTriangle;

/**
 * A101897 Triangle whose column k is column 0 of its (k+1)-st power and whose positive-index row sums vanish.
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
