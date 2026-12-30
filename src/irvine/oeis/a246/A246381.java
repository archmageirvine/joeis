package irvine.oeis.a246;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A246381 Triangular matrix T defined by T = exp(L) where L(n,k) = C(2*n, 2*k+1)/2, as read by rows n &gt;= 0, k=0..n.
 * @author Gregory Morse
 */
public class A246381 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    // L is strictly lower triangular. Evaluate the truncated exponential
    // using 2*L, with a common denominator of 2^n * n!.
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    row[n] = Z.ONE;
    Z den = Z.ONE;
    for (int r = n; r > 0; --r) {
      for (int k = 0; k < n; ++k) {
        Z sum = Z.ZERO;
        for (int j = k + 1; j <= n; ++j) {
          sum = sum.add(row[j].multiply(Binomial.binomial(2 * j, 2 * k + 1)));
        }
        row[k] = sum;
      }
      den = den.multiply(2L * r);
      row[n] = den;
    }
    for (int k = 0; k <= n; ++k) {
      row[k] = row[k].divide(den);
    }
    return row;
  }
}
