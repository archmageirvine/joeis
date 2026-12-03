package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Column k is column 0 of the (k+1)-st power of a unit lower triangular matrix.
 * @author Gregory Morse
 */
public class UnitMatrixColumnPowerTriangle extends CompletedTriangleView {

  /**
   * Construct the triangle.
   * @param triangle base matrix
   */
  protected UnitMatrixColumnPowerTriangle(final Triangle triangle) {
    super(triangle);
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = UnitTriangularMatrix.powerRow(mSource::get, n - k, k + 1L)[0];
    }
    return row;
  }
}
