package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A112911 Triangle whose inverse has entries -(k+1)*T(n-k-1,0) below the diagonal.
 * @author Gregory Morse
 */
public class A112911 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = n - 1; k >= 0; --k) {
      Z sum = Z.ZERO;
      for (int j = k + 1; j <= n; ++j) {
        sum = sum.add(row[j].multiply(get(j - k - 1, 0)));
      }
      row[k] = sum.multiply(k + 1L);
    }
    return row;
  }
}
