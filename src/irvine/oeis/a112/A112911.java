package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A112911 Triangle T, read by rows, such that the matrix inverse satisfies: [T^-1](n,k) = -(k+1)*T(n-1,0) for n&gt;k&gt;=0, with T(n,n)=1 for n&gt;=0.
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
