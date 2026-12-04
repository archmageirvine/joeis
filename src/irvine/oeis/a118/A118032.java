package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A118032 Triangle T, read by rows, such that diagonal 2*n of T equals diagonal n of T^2 and diagonal 2*n+1 of T equals diagonal n of T*U: [T^2](n,k) = T(2*n-k,k) and [T*U](n,k) = T(2*n+1-k,k) for n&gt;=k, k&gt;=0, where U = SHIFT_UP(T).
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
