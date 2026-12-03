package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * A unit lower triangular matrix whose column k is the first column of its (k+1)-st power.
 * @author Gregory Morse
 */
public abstract class PowerColumnRecurrenceTriangle extends CompletedRowTriangle {

  /**
   * Compute the initial coefficient from the already determined rest of the row.
   * @param n row
   * @param row coefficients in columns 1 through n
   * @return the coefficient in column 0
   */
  protected abstract Z leadingTerm(final int n, final Z[] row);

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    if (n > 0) {
      for (int k = 1; k < n; ++k) {
        Z sum = Z.ZERO;
        for (int j = 0; j <= n - k; ++j) {
          sum = sum.add(get(n - k, j).multiply(get(j + k - 1, k - 1)));
        }
        row[k] = sum;
      }
      row[0] = leadingTerm(n, row);
    }
    return row;
  }
}
