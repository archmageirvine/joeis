package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * The product of a lower triangular matrix and its upward shift with the main diagonal removed.
 * @author Gregory Morse
 */
public class UpwardShiftProductTriangle extends CompletedRowTriangle {

  private final Triangle mTriangle;
  private int mSourceRow = -1;

  /**
   * Construct the product.
   * @param triangle base matrix
   */
  public UpwardShiftProductTriangle(final Triangle triangle) {
    mTriangle = triangle;
  }

  @Override
  protected Z[] computeRow(final int n) {
    while (mSourceRow < n + 1) {
      ++mSourceRow;
      for (int k = 0; k <= mSourceRow; ++k) {
        mTriangle.next();
      }
    }
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      Z sum = Z.ZERO;
      for (int j = k; j <= n; ++j) {
        sum = sum.add(mTriangle.get(n, j).multiply(mTriangle.get(j + 1, k)));
      }
      row[k] = sum;
    }
    return row;
  }
}
