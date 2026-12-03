package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * A unit triangle whose lower entries are adjacent sums from the previous row of a matrix power.
 * @author Gregory Morse
 */
public class AdjacentPowerTriangle extends CompletedRowTriangle {

  private final int mPower;

  /**
   * Construct the triangle.
   * @param power matrix exponent
   */
  protected AdjacentPowerTriangle(final int power) {
    mPower = power;
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    if (n > 0) {
      final Z[] prev = UnitTriangularMatrix.powerRow(this::get, n - 1, mPower);
      row[0] = prev[0];
      for (int k = 1; k < n; ++k) {
        row[k] = prev[k - 1].add(prev[k]);
      }
    }
    return row;
  }
}
