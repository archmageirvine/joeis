package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A132623 Triangle T, read by rows, where T(n,k) = Sum_{j=1..n-k-1} [T^j](n-1,k) with T(n+1,n) = n+1 and T(n,n)=0 for n&gt;=0, where T^n denotes the n-th matrix power of T.
 * @author Gregory Morse
 */
public class A132623 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ZERO;
    if (n > 0) {
      row[n - 1] = Z.valueOf(n);
      // The sum of the positive powers is T + T^2 + ... = T + (T + T^2 + ...)T.
      for (int k = n - 2; k >= 0; --k) {
        Z sum = get(n - 1, k);
        for (int j = k + 1; j < n - 1; ++j) {
          sum = sum.add(row[j].multiply(get(j, k)));
        }
        row[k] = sum;
      }
    }
    return row;
  }
}
