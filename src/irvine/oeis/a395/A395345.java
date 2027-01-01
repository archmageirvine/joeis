package irvine.oeis.a395;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A395345 Triangle read by rows: T(n, k) = k * T(n, k+1) + T(n-1, k-1) - (n-k-1) * T(n-1, k) with T(n, 0) = 0^n, T(n, k) = 0 for k &lt; 0 or k &gt; n.
 * @author Gregory Morse
 */
public class A395345 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = n - 1; k >= 0; --k) {
      row[k] = row[k + 1].multiply(k).add(get(n - 1, k - 1)).subtract(get(n - 1, k).multiply(n - k - 1));
    }
    return row;
  }
}
