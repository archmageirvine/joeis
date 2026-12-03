package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A115085 Triangle built from dot products of row n-1 and column k+1.
 * @author Gregory Morse
 */
public class A115085 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    if (n > 0) {
      row[n - 1] = Z.valueOf(n);
    }
    for (int k = n - 2; k >= 0; --k) {
      Z sum = get(n - 1, n - 1).multiply(row[k + 1]);
      for (int j = k; j < n - 1; ++j) {
        sum = sum.add(get(n - 1, j).multiply(get(j + 1, k + 1)));
      }
      row[k] = sum;
    }
    return row;
  }
}
