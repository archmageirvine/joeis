package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A107717 Triangular matrix T, read by rows, that satisfies: SHIFT_LEFT(column 0 of T^((3*p-1)/3)) = (3*p-1)*(column p of T), or [T^((3*p-1)/3)](m,0) = (3*p-1)*T(p+m,p) for all m&gt;=1 and p&gt;=0.
 * @author Gregory Morse
 */
public class A107717 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = n - 1; k >= 0; --k) {
      Z sum = row[k + 1].multiply(3L * (k + 1));
      for (int j = 1; j < n - k; ++j) {
        sum = sum.add(get(j, 0).multiply(row[j + k + 1]));
      }
      row[k] = sum;
    }
    return row;
  }
}
