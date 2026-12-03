package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A121391 Triangle whose column k agrees with the downward shift of column k of its (k+1)-st power.
 * @author Gregory Morse
 */
public class A121391 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = 0; k < n; ++k) {
      row[k] = UnitTriangularMatrix.powerRow(this::get, n - 1, k + 1L)[k];
    }
    return row;
  }
}
