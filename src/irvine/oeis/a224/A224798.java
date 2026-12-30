package irvine.oeis.a224;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A224798 Triangle T, read by rows, where the matrix square T^2 results in shifting T right one column to drop the secondary diagonal (which consists of powers of 2).
 * @author Gregory Morse
 */
public class A224798 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    if (n > 0) {
      row[n - 1] = Z.ONE.shiftLeft(n - 1);
    }
    for (int k = n - 2; k >= 0; --k) {
      Z sum = row[k + 1];
      for (int j = k + 1; j < n; ++j) {
        sum = sum.add(row[j].multiply(get(j, k + 1)));
      }
      row[k] = sum;
    }
    return row;
  }
}
