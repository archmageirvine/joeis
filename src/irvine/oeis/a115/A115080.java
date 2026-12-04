package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A115080 Triangle, read by rows, where T(n,k) equals the dot product of the vector of terms in row n that are to the right of T(n,k) with the vector of terms in column k that are above T(n,k): T(n,k) = Sum_{j=0..n-k-1} T(n,j+k+1)*T(j+k,k) for n &gt; k+1 &gt; 0, with T(n,n) = 1 and T(n,n-1) = n (n&gt;=1).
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
