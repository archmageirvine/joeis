package irvine.oeis.triangle;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Rows assembled from flattened powers of the triangle itself.
 * @author Gregory Morse
 */
public class FlattenedPowerTriangle extends CompletedRowTriangle {

  private final boolean mByColumn;

  /**
   * Construct the triangle.
   * @param byColumn whether powers appear in columns rather than diagonals
   */
  protected FlattenedPowerTriangle(final boolean byColumn) {
    mByColumn = byColumn;
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    if (n < 2) {
      Arrays.fill(row, Z.ONE);
    } else {
      for (int k = 0; k <= n; ++k) {
        final int index = mByColumn ? n - k : k;
        final int r = (int) ((Functions.SQRT.l(8L * index + 1) - 1) / 2);
        final int c = (int) (index - (long) r * (r + 1) / 2);
        row[k] = (mByColumn ? UnitTriangularMatrix.powerRow(this::get, r, k + 1L)
                            : LowerMatrixPowerTriangle.powerRow(this, r, n - k + 1L))[c];
      }
    }
    return row;
  }
}
