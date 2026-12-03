package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A167015 Row n reverses the first n entries in column 0 of its nth power, then appends 1.
 * @author Gregory Morse
 */
public class A167015 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = 0; k < n; ++k) {
      row[k] = UnitTriangularMatrix.powerRow(this::get, n - k - 1, n)[0];
    }
    return row;
  }
}
