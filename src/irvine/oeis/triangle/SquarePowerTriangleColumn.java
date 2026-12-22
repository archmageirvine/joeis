package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A column of the unit lower triangular matrix whose nth row in its nth power
 * consists of the coefficients of (n^2+x)^n.
 * @author Gregory Morse
 */
public class SquarePowerTriangleColumn extends Sequence0 {

  private final int mColumn;
  private final List<Z[]> mRows = new ArrayList<>();

  /**
   * Construct the first 30 entries of the column, starting at its diagonal.
   * @param column the column
   */
  protected SquarePowerTriangleColumn(final int column) {
    mColumn = column;
  }

  @Override
  public Z next() {
    if (mRows.size() == 30) {
      return null;
    }
    // Restrict to rows and columns at or above the starting index. Smaller
    // columns cannot contribute to this column of a lower triangular power.
    final int n = mRows.size() + mColumn;
    final Z[] powered = UnitTriangularMatrix.binomialRow(n, (long) n * n);
    final Z[] row = UnitTriangularMatrix.solvePowerRow((j, k) -> mRows.get(j)[k],
      Arrays.copyOfRange(powered, mColumn, powered.length), n);
    mRows.add(row);
    return row[0];
  }
}
