package irvine.oeis.a102;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A102086 Triangular matrix, read by rows, that satisfies: T(n,k) = [T^2](n-1,k) when n&gt;k&gt;=0, with T(n,n) = (n+1).
 * @author Gregory Morse
 */
public class A102086 extends CompletedRowTriangle {

  private final int[] mCoefficients;

  /**
   * Construct the triangle.
   * @param coefficients coefficients of T, T^2, ... in the shifted matrix
   */
  protected A102086(final int... coefficients) {
    mCoefficients = coefficients;
  }

  /** Construct the sequence. */
  public A102086() {
    this(0, 1);
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    if (n > 0) {
      // Evaluate the last row of the polynomial in the preceding matrix.
      for (int r = mCoefficients.length - 1; r >= 0; --r) {
        row[n - 1] = row[n - 1].add(mCoefficients[r]);
        for (int k = 0; k < n; ++k) {
          Z sum = Z.ZERO;
          for (int j = k; j < n; ++j) {
            sum = sum.add(row[j].multiply(get(j, k)));
          }
          row[k] = sum;
        }
      }
    }
    row[n] = Z.valueOf(n + 1);
    return row;
  }
}
