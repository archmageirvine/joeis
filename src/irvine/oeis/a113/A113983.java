package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A113983 Triangle whose interior entries sum a shifted entry and an entry of the matrix square two rows above.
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
