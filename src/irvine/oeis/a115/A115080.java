package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A115080 Triangle constructed from dot products of the current row and a preceding column.
 * @author Gregory Morse
 */
public class A115080 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    if (n > 0) {
      row[n - 1] = Z.valueOf(n);
    }
    for (int k = n - 2; k >= 0; --k) {
      Z sum = Z.ZERO;
      for (int j = k + 1; j <= n; ++j) {
        sum = sum.add(row[j].multiply(get(j - 1, k)));
      }
      row[k] = sum;
    }
    return row;
  }
}
