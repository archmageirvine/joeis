package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A113983 Triangle, read by rows, such that T(n,k) = T(n-1,k-1) + [T^2](n-2,k-1) with T(n,0) = T(n,n) = 1 for n&gt;=0, k&gt;=0.
 * @author Gregory Morse
 */
public class A113983 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[0] = Z.ONE;
    row[n] = Z.ONE;
    if (n > 1) {
      final Z[] square = UnitTriangularMatrix.powerRow(this::get, n - 2, 2);
      for (int k = 1; k < n; ++k) {
        row[k] = get(n - 1, k - 1).add(square[k - 1]);
      }
    }
    return row;
  }
}
