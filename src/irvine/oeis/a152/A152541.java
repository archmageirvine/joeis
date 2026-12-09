package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A152541 Triangle, read by rows, where T(n,k) = Sum_{i=k..n-1} T(n-1,i)*T(i+1,k+1) for n&gt;k with T(n,n) = n+1 for n&gt;=0.
 * @author Gregory Morse
 */
public class A152541 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.valueOf(n + 1L);
    for (int k = n - 1; k >= 0; --k) {
      Z sum = get(n - 1, n - 1).multiply(row[k + 1]);
      for (int i = k; i < n - 1; ++i) {
        sum = sum.add(get(n - 1, i).multiply(get(i + 1, k + 1)));
      }
      row[k] = sum;
    }
    return row;
  }
}
