package irvine.oeis.a394;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A394318 Triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n, read by rows, where T(0,0) = 1 and T(n,k) = 2*(k+1)*(2*k+1) * T(n-1,k+1) + (4*(4*k + 1)*n + 8*k^2 - 8*k - 3) * T(n-1,k) + 2*(4*n + 2*k - 5)*(2*n + k - 1) * T(n-1,k-1), with T(n,k) = 0 if k &lt; 0 or k &gt;= n+1.
 * @author Gregory Morse
 */
public class A394318 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    if (n == 0) {
      row[0] = Z.ONE;
    } else {
      for (int k = 0; k <= n; ++k) {
        row[k] = get(n - 1, k + 1).multiply(2L * (k + 1) * (2L * k + 1))
          .add(get(n - 1, k).multiply(4L * (4L * k + 1) * n + 8L * k * (k - 1) - 3))
          .add(get(n - 1, k - 1).multiply(2L * (4L * n + 2L * k - 5) * (2L * n + k - 1)));
      }
    }
    return row;
  }
}
