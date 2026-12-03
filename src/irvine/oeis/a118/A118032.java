package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A118032 Triangle whose even and odd diagonals are given by its square and its product with an upward shift.
 * @author Gregory Morse
 */
public class A118032 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    if (n > 0) {
      row[n - 1] = Z.valueOf(n);
      for (int k = 0; k < n - 1; ++k) {
        final int m = k + (n - k) / 2;
        final int shift = (n - k) & 1;
        Z sum = Z.ZERO;
        for (int j = k; j <= m; ++j) {
          sum = sum.add(get(m, j).multiply(get(j + shift, k)));
        }
        row[k] = sum;
      }
    }
    return row;
  }
}
