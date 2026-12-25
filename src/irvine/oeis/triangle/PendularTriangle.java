package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Triangles whose rows are filled alternately from the left and right.
 * @author Gregory Morse
 */
public class PendularTriangle extends CompletedRowTriangle {

  private final int mMultiplier;

  /**
   * Construct the triangle.
   * @param multiplier right-side multiplier, with -1 for the Catalan variant
   */
  protected PendularTriangle(final int multiplier) {
    mMultiplier = multiplier;
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ZERO;
    row[0] = Z.ONE;
    for (int k = 0; k < n - k; ++k) {
      if (k > 0) {
        row[k] = row[n - k].add(get(n - 1, k));
      }
      final int j = n - k - 1;
      if (j > k) {
        row[j] = row[k].add(get(n - 1, j).multiply(mMultiplier));
        if (mMultiplier < 0) {
          row[j] = row[j].subtract(get(n - 1, j + 1));
        }
      }
    }
    return row;
  }
}
