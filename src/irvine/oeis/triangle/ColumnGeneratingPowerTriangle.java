package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Triangles whose column generating functions are powers of partial row sums.
 * @author Gregory Morse
 */
public class ColumnGeneratingPowerTriangle extends CompletedRowTriangle {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final boolean mCurrentRow;

  /**
   * Construct the triangle.
   * @param currentRow whether each input coefficient uses the row on its own index or the preceding one
   */
  protected ColumnGeneratingPowerTriangle(final boolean currentRow) {
    mCurrentRow = currentRow;
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = n - 1; k >= 0; --k) {
      final int degree = n - k;
      final List<Z> base = new ArrayList<>(degree + 1);
      base.add(Z.ONE);
      for (int d = 1; d <= degree; ++d) {
        final int r = k + d - (mCurrentRow ? 0 : 1);
        Z sum = Z.ZERO;
        for (int j = k + (mCurrentRow ? 1 : 0); j <= r; ++j) {
          sum = sum.add(r == n ? row[j] : get(r, j));
        }
        base.add(sum);
      }
      row[k] = RING.pow(RING.create(base), k + 1, degree).coeff(degree);
    }
    return row;
  }
}
