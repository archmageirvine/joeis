package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Evaluate a fixed column of arbitrary integer powers of a unit lower triangular matrix.
 * @author Gregory Morse
 */
final class MatrixPowerColumn {

  private final Triangle mTriangle;
  private final int mColumn;
  private int mRow = -1;

  MatrixPowerColumn(final Triangle triangle, final int column) {
    mTriangle = triangle;
    mColumn = column;
  }

  Z get(final int n, final long power) {
    final int row = Math.addExact(n, mColumn);
    while (mRow < row) {
      ++mRow;
      for (int k = 0; k <= mRow; ++k) {
        mTriangle.next();
      }
    }
    return UnitTriangularMatrix.powerRow(mTriangle::get, row, power)[mColumn];
  }
}
